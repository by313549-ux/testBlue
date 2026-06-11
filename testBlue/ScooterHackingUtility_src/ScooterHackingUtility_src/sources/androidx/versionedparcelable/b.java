package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import n.a;

/* loaded from: classes.dex */
class b extends a {

    /* renamed from: d  reason: collision with root package name */
    private final SparseIntArray f3429d;

    /* renamed from: e  reason: collision with root package name */
    private final Parcel f3430e;

    /* renamed from: f  reason: collision with root package name */
    private final int f3431f;

    /* renamed from: g  reason: collision with root package name */
    private final int f3432g;

    /* renamed from: h  reason: collision with root package name */
    private final String f3433h;

    /* renamed from: i  reason: collision with root package name */
    private int f3434i;

    /* renamed from: j  reason: collision with root package name */
    private int f3435j;

    /* renamed from: k  reason: collision with root package name */
    private int f3436k;

    /* INFO: Access modifiers changed from: package-private */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new a(), new a(), new a());
    }

    private b(Parcel parcel, int i8, int i9, String str, a<String, Method> aVar, a<String, Method> aVar2, a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f3429d = new SparseIntArray();
        this.f3434i = -1;
        this.f3435j = 0;
        this.f3436k = -1;
        this.f3430e = parcel;
        this.f3431f = i8;
        this.f3432g = i9;
        this.f3435j = i8;
        this.f3433h = str;
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr != null) {
            this.f3430e.writeInt(bArr.length);
            this.f3430e.writeByteArray(bArr);
            return;
        }
        this.f3430e.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f3430e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i8) {
        this.f3430e.writeInt(i8);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f3430e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f3430e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i8 = this.f3434i;
        if (i8 >= 0) {
            int i9 = this.f3429d.get(i8);
            int dataPosition = this.f3430e.dataPosition();
            this.f3430e.setDataPosition(i9);
            this.f3430e.writeInt(dataPosition - i9);
            this.f3430e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f3430e;
        int dataPosition = parcel.dataPosition();
        int i8 = this.f3435j;
        if (i8 == this.f3431f) {
            i8 = this.f3432g;
        }
        return new b(parcel, dataPosition, i8, this.f3433h + "  ", this.f3426a, this.f3427b, this.f3428c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f3430e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int readInt = this.f3430e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f3430e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f3430e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i8) {
        while (this.f3435j < this.f3432g) {
            int i9 = this.f3436k;
            if (i9 == i8) {
                return true;
            }
            if (String.valueOf(i9).compareTo(String.valueOf(i8)) > 0) {
                return false;
            }
            this.f3430e.setDataPosition(this.f3435j);
            int readInt = this.f3430e.readInt();
            this.f3436k = this.f3430e.readInt();
            this.f3435j += readInt;
        }
        return this.f3436k == i8;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f3430e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public <T extends Parcelable> T q() {
        return (T) this.f3430e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f3430e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i8) {
        a();
        this.f3434i = i8;
        this.f3429d.put(i8, this.f3430e.dataPosition());
        E(0);
        E(i8);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z7) {
        this.f3430e.writeInt(z7 ? 1 : 0);
    }
}
