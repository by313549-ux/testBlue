package android.support.v4.media.session;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.e;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes.dex */
public abstract class c implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    final Object f188a;

    /* renamed from: b  reason: collision with root package name */
    a f189b;

    /* loaded from: classes.dex */
    private static class a implements e.a {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<c> f190a;

        a(c cVar) {
            this.f190a = new WeakReference<>(cVar);
        }

        @Override // android.support.v4.media.session.e.a
        public void a(List<?> list) {
            c cVar = this.f190a.get();
            if (cVar != null) {
                cVar.e(MediaSessionCompat.QueueItem.s(list));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void b(CharSequence charSequence) {
            c cVar = this.f190a.get();
            if (cVar != null) {
                cVar.f(charSequence);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void c() {
            c cVar = this.f190a.get();
            if (cVar != null) {
                cVar.g();
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void d(Bundle bundle) {
            c cVar = this.f190a.get();
            if (cVar != null) {
                cVar.b(bundle);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void e(Object obj) {
            c cVar = this.f190a.get();
            if (cVar != null && cVar.f189b == null) {
                cVar.d(PlaybackStateCompat.r(obj));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void f(Object obj) {
            c cVar = this.f190a.get();
            if (cVar != null) {
                cVar.c(MediaMetadataCompat.r(obj));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void g(int i8, int i9, int i10, int i11, int i12) {
            c cVar = this.f190a.get();
            if (cVar != null) {
                cVar.a(new d(i8, i9, i10, i11, i12));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void h(String str, Bundle bundle) {
            c cVar = this.f190a.get();
            if (cVar == null) {
                return;
            }
            if (cVar.f189b == null || Build.VERSION.SDK_INT >= 23) {
                cVar.h(str, bundle);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends a.AbstractBinderC0010a {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<c> f191a;

        /* INFO: Access modifiers changed from: package-private */
        public b(c cVar) {
            this.f191a = new WeakReference<>(cVar);
        }

        public void a(List<MediaSessionCompat.QueueItem> list) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(5, list, null);
            }
        }

        public void b(CharSequence charSequence) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(6, charSequence, null);
            }
        }

        public void c() {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(8, null, null);
            }
        }

        public void d(Bundle bundle) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(7, bundle, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void e(boolean z7) {
        }

        public void g(MediaMetadataCompat mediaMetadataCompat) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(3, mediaMetadataCompat, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void h(int i8) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(9, Integer.valueOf(i8), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void i(boolean z7) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(11, Boolean.valueOf(z7), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void j(int i8) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(12, Integer.valueOf(i8), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void k() {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(13, null, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void l(PlaybackStateCompat playbackStateCompat) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void m(String str, Bundle bundle) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(1, str, bundle);
            }
        }

        public void o(ParcelableVolumeInfo parcelableVolumeInfo) {
            c cVar = this.f191a.get();
            if (cVar != null) {
                cVar.i(4, parcelableVolumeInfo != null ? new d(parcelableVolumeInfo.f165a, parcelableVolumeInfo.f166c, parcelableVolumeInfo.f167d, parcelableVolumeInfo.f168e, parcelableVolumeInfo.f169g) : null, null);
            }
        }
    }

    public c() {
        b bVar;
        if (Build.VERSION.SDK_INT >= 21) {
            bVar = e.a(new a(this));
        } else {
            b bVar2 = new b(this);
            this.f189b = bVar2;
            bVar = bVar2;
        }
        this.f188a = bVar;
    }

    public void a(d dVar) {
    }

    public void b(Bundle bundle) {
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        i(8, null, null);
    }

    public void c(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void d(PlaybackStateCompat playbackStateCompat) {
    }

    public void e(List<MediaSessionCompat.QueueItem> list) {
    }

    public void f(CharSequence charSequence) {
    }

    public void g() {
    }

    public void h(String str, Bundle bundle) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i(int i8, Object obj, Bundle bundle) {
    }
}
