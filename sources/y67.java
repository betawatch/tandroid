// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y67 implements i47 {
    public final vq5 a;
    public final int b;

    public y67(vq5 vq5Var, int i) {
        this.a = vq5Var;
        this.b = i;
    }

    @Override // i47
    public final void a(int i, hja hjaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = hjaVar.a();
        uq5 uq5Var = (uq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            drh.a(obtain, a);
            drh.a(obtain, bundle);
            uq5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // i47
    public final void b(int i) {
        uq5 uq5Var = (uq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            uq5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // i47
    public final void c(int i, int i2, int i3) {
        uq5 uq5Var = (uq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            uq5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // i47
    public final void d(int i, t96 t96Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(t96.d, t96Var.a);
        bundle.putLong(t96.e, t96Var.b);
        bundle.putBundle(t96.g, t96Var.c.a());
        bundle.putInt(t96.f, 4);
        uq5 uq5Var = (uq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            drh.a(obtain, bundle);
            uq5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // i47
    public final void e() {
        z0i.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != y67.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((y67) obj).a.asBinder());
    }

    @Override // i47
    public final void f(int i, dq8 dq8Var) {
        Bundle b = dq8Var.b();
        uq5 uq5Var = (uq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            drh.a(obtain, b);
            uq5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // i47
    public final void i(int i, gka gkaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(gka.e, gkaVar.a);
        bundle.putBundle(gka.f, gkaVar.b);
        bundle.putLong(gka.g, gkaVar.c);
        tja tjaVar = gkaVar.d;
        if (tjaVar != null) {
            bundle.putBundle(gka.h, tjaVar.a());
        }
        uq5 uq5Var = (uq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            drh.a(obtain, bundle);
            uq5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // i47
    public final void n(int i, oq8 oq8Var, dq8 dq8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        wyh.q(i2 != 0);
        ?? r3 = (z || !dq8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !dq8Var.a(30);
        vq5 vq5Var = this.a;
        if (i2 < 2) {
            Bundle f = oq8Var.e(dq8Var, z, true).f(i2);
            uq5 uq5Var = (uq5) vq5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                drh.a(obtain, f);
                obtain.writeInt(r3);
                uq5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = oq8Var.e(dq8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(nq8.a, r3);
        bundle.putBoolean(nq8.b, z3);
        uq5 uq5Var2 = (uq5) vq5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            drh.a(obtain, f2);
            drh.a(obtain, bundle);
            uq5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    @Override // i47
    public final void o(int i, dka dkaVar, boolean z, boolean z2, int i2) {
        Bundle b = dkaVar.a(z, z2).b(i2);
        uq5 uq5Var = (uq5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            drh.a(obtain, b);
            uq5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
