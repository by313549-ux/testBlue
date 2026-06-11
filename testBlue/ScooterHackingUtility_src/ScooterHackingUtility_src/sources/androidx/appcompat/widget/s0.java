package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import d.f;
import i0.c;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
class s0 extends c implements View.OnClickListener {
    private final int H;
    private ColorStateList L0;

    /* renamed from: q  reason: collision with root package name */
    private final SearchView f1135q;

    /* renamed from: x  reason: collision with root package name */
    private final SearchableInfo f1136x;

    /* renamed from: y  reason: collision with root package name */
    private final Context f1137y;

    /* renamed from: z  reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f1138z;
    private boolean Q = false;
    private int K0 = 1;
    private int M0 = -1;
    private int N0 = -1;
    private int O0 = -1;
    private int P0 = -1;
    private int Q0 = -1;
    private int R0 = -1;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final TextView f1139a;

        /* renamed from: b  reason: collision with root package name */
        public final TextView f1140b;

        /* renamed from: c  reason: collision with root package name */
        public final ImageView f1141c;

        /* renamed from: d  reason: collision with root package name */
        public final ImageView f1142d;

        /* renamed from: e  reason: collision with root package name */
        public final ImageView f1143e;

        public a(View view) {
            this.f1139a = (TextView) view.findViewById(16908308);
            this.f1140b = (TextView) view.findViewById(16908309);
            this.f1141c = (ImageView) view.findViewById(16908295);
            this.f1142d = (ImageView) view.findViewById(16908296);
            this.f1143e = (ImageView) view.findViewById(f.q_res_0x7f0a0110);
        }
    }

    public s0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f1135q = searchView;
        this.f1136x = searchableInfo;
        this.H = searchView.getSuggestionCommitIconResId();
        this.f1137y = context;
        this.f1138z = weakHashMap;
    }

    private void A(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1138z.put(str, drawable.getConstantState());
        }
    }

    private void B(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable k(String str) {
        Drawable.ConstantState constantState = this.f1138z.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence l(CharSequence charSequence) {
        if (this.L0 == null) {
            TypedValue typedValue = new TypedValue();
            this.f1137y.getTheme().resolveAttribute(d.a.L_res_0x7f0403ed, typedValue, true);
            this.L0 = this.f1137y.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.L0, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable m(ComponentName componentName) {
        String nameNotFoundException;
        ActivityInfo activityInfo;
        int iconResource;
        PackageManager packageManager = this.f1137y.getPackageManager();
        try {
            activityInfo = packageManager.getActivityInfo(componentName, 128);
            iconResource = activityInfo.getIconResource();
        } catch (PackageManager.NameNotFoundException e8) {
            nameNotFoundException = e8.toString();
        }
        if (iconResource == 0) {
            return null;
        }
        Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
        if (drawable != null) {
            return drawable;
        }
        nameNotFoundException = "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString();
        Log.w("SuggestionsAdapter", nameNotFoundException);
        return null;
    }

    private Drawable n(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.f1138z.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = this.f1138z.get(flattenToShortString);
            if (constantState2 == null) {
                return null;
            }
            return constantState2.newDrawable(this.f1137y.getResources());
        }
        Drawable m8 = m(componentName);
        if (m8 != null) {
            constantState = m8.getConstantState();
        }
        this.f1138z.put(flattenToShortString, constantState);
        return m8;
    }

    public static String o(Cursor cursor, String str) {
        return w(cursor, cursor.getColumnIndex(str));
    }

    private Drawable p() {
        Drawable n8 = n(this.f1136x.getSearchActivity());
        return n8 != null ? n8 : this.f1137y.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable q(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return r(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            } else {
                InputStream openInputStream = this.f1137y.getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                    Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                    try {
                        openInputStream.close();
                    } catch (IOException e8) {
                        Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e8);
                    }
                    return createFromStream;
                }
                throw new FileNotFoundException("Failed to open " + uri);
            }
        } catch (FileNotFoundException e9) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e9.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e9.getMessage());
        return null;
    }

    private Drawable s(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1137y.getPackageName() + "/" + parseInt;
            Drawable k8 = k(str2);
            if (k8 != null) {
                return k8;
            }
            Drawable d8 = androidx.core.content.a.d(this.f1137y, parseInt);
            A(str2, d8);
            return d8;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable k9 = k(str);
            if (k9 != null) {
                return k9;
            }
            Drawable q8 = q(Uri.parse(str));
            A(str, q8);
            return q8;
        }
    }

    private Drawable t(Cursor cursor) {
        int i8 = this.P0;
        if (i8 == -1) {
            return null;
        }
        Drawable s8 = s(cursor.getString(i8));
        return s8 != null ? s8 : p();
    }

    private Drawable u(Cursor cursor) {
        int i8 = this.Q0;
        if (i8 == -1) {
            return null;
        }
        return s(cursor.getString(i8));
    }

    private static String w(Cursor cursor, int i8) {
        if (i8 == -1) {
            return null;
        }
        try {
            return cursor.getString(i8);
        } catch (Exception e8) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e8);
            return null;
        }
    }

    private void y(ImageView imageView, Drawable drawable, int i8) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i8);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void z(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // i0.a, i0.b.a
    public CharSequence a(Cursor cursor) {
        String o8;
        String o9;
        if (cursor == null) {
            return null;
        }
        String o10 = o(cursor, "suggest_intent_query");
        if (o10 != null) {
            return o10;
        }
        if (this.f1136x.shouldRewriteQueryFromData() && (o9 = o(cursor, "suggest_intent_data")) != null) {
            return o9;
        }
        if (!this.f1136x.shouldRewriteQueryFromText() || (o8 = o(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return o8;
    }

    @Override // i0.a, i0.b.a
    public void b(Cursor cursor) {
        if (this.Q) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.b(cursor);
            if (cursor != null) {
                this.M0 = cursor.getColumnIndex("suggest_text_1");
                this.N0 = cursor.getColumnIndex("suggest_text_2");
                this.O0 = cursor.getColumnIndex("suggest_text_2_url");
                this.P0 = cursor.getColumnIndex("suggest_icon_1");
                this.Q0 = cursor.getColumnIndex("suggest_icon_2");
                this.R0 = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e8) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e8);
        }
    }

    @Override // i0.b.a
    public Cursor d(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f1135q.getVisibility() == 0 && this.f1135q.getWindowVisibility() == 0) {
            try {
                Cursor v7 = v(this.f1136x, charSequence2, 50);
                if (v7 != null) {
                    v7.getCount();
                    return v7;
                }
            } catch (RuntimeException e8) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e8);
            }
        }
        return null;
    }

    @Override // i0.a
    public void e(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i8 = this.R0;
        int i9 = i8 != -1 ? cursor.getInt(i8) : 0;
        if (aVar.f1139a != null) {
            z(aVar.f1139a, w(cursor, this.M0));
        }
        if (aVar.f1140b != null) {
            String w7 = w(cursor, this.O0);
            CharSequence l8 = w7 != null ? l(w7) : w(cursor, this.N0);
            if (TextUtils.isEmpty(l8)) {
                TextView textView = aVar.f1139a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f1139a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f1139a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f1139a.setMaxLines(1);
                }
            }
            z(aVar.f1140b, l8);
        }
        ImageView imageView = aVar.f1141c;
        if (imageView != null) {
            y(imageView, t(cursor), 4);
        }
        ImageView imageView2 = aVar.f1142d;
        if (imageView2 != null) {
            y(imageView2, u(cursor), 8);
        }
        int i10 = this.K0;
        if (i10 == 2 || (i10 == 1 && (i9 & 1) != 0)) {
            aVar.f1143e.setVisibility(0);
            aVar.f1143e.setTag(aVar.f1139a.getText());
            aVar.f1143e.setOnClickListener(this);
            return;
        }
        aVar.f1143e.setVisibility(8);
    }

    @Override // i0.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i8, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i8, view, viewGroup);
        } catch (RuntimeException e8) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e8);
            View g8 = g(this.f1137y, c(), viewGroup);
            if (g8 != null) {
                ((a) g8.getTag()).f1139a.setText(e8.toString());
            }
            return g8;
        }
    }

    @Override // i0.a, android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i8, view, viewGroup);
        } catch (RuntimeException e8) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e8);
            View h8 = h(this.f1137y, c(), viewGroup);
            if (h8 != null) {
                ((a) h8.getTag()).f1139a.setText(e8.toString());
            }
            return h8;
        }
    }

    @Override // i0.c, i0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        View h8 = super.h(context, cursor, viewGroup);
        h8.setTag(new a(h8));
        ((ImageView) h8.findViewById(f.q_res_0x7f0a0110)).setImageResource(this.H);
        return h8;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        B(c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        B(c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1135q.U((CharSequence) tag);
        }
    }

    Drawable r(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f1137y.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            parseInt = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                        }
                    } else if (size == 2) {
                        parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException("More than two path segments: " + uri);
                    }
                    if (parseInt != 0) {
                        return resourcesForApplication.getDrawable(parseInt);
                    }
                    throw new FileNotFoundException("No resource found for: " + uri);
                }
                throw new FileNotFoundException("No path: " + uri);
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException("No package found for authority: " + uri);
            }
        } else {
            throw new FileNotFoundException("No authority: " + uri);
        }
    }

    Cursor v(SearchableInfo searchableInfo, String str, int i8) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        if (i8 > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i8));
        }
        return this.f1137y.getContentResolver().query(fragment.build(), null, suggestSelection, strArr, null);
    }

    public void x(int i8) {
        this.K0 = i8;
    }
}
