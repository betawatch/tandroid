// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zb7 implements k97 {
    public final gw5 a;
    public final int b;

    public zb7(gw5 gw5Var, int i) {
        this.a = gw5Var;
        this.b = i;
    }

    @Override // k97
    public final void a(int i, wqa wqaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = wqaVar.a();
        fw5 fw5Var = (fw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ivg.a(obtain, a);
            ivg.a(obtain, bundle);
            fw5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // k97
    public final void b(int i) {
        fw5 fw5Var = (fw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            fw5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // k97
    public final void c(int i, int i2, int i3) {
        fw5 fw5Var = (fw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            fw5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // k97
    public final void d(int i, pf6 pf6Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(pf6.d, pf6Var.a);
        bundle.putLong(pf6.e, pf6Var.b);
        bundle.putBundle(pf6.g, pf6Var.c.a());
        bundle.putInt(pf6.f, 4);
        fw5 fw5Var = (fw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ivg.a(obtain, bundle);
            fw5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // k97
    public final void e() {
        f5h.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != zb7.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((zb7) obj).a.asBinder());
    }

    @Override // k97
    public final void f(int i, vv8 vv8Var) {
        Bundle b = vv8Var.b();
        fw5 fw5Var = (fw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ivg.a(obtain, b);
            fw5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // k97
    public final void h(int i, vra vraVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(vra.e, vraVar.a);
        bundle.putBundle(vra.f, vraVar.b);
        bundle.putLong(vra.g, vraVar.c);
        ira iraVar = vraVar.d;
        if (iraVar != null) {
            bundle.putBundle(vra.h, iraVar.a());
        }
        fw5 fw5Var = (fw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ivg.a(obtain, bundle);
            fw5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // k97
    public final void i(int i, gw8 gw8Var, vv8 vv8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        v2h.q(i2 != 0);
        ?? r3 = (z || !vv8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !vv8Var.a(30);
        gw5 gw5Var = this.a;
        if (i2 < 2) {
            Bundle f = gw8Var.e(vv8Var, z, true).f(i2);
            fw5 fw5Var = (fw5) gw5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                ivg.a(obtain, f);
                obtain.writeInt(r3);
                fw5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = gw8Var.e(vv8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(fw8.a, r3);
        bundle.putBoolean(fw8.b, z3);
        fw5 fw5Var2 = (fw5) gw5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ivg.a(obtain, f2);
            ivg.a(obtain, bundle);
            fw5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    @Override // k97
    public final void j(int i, sra sraVar, boolean z, boolean z2, int i2) {
        Bundle b = sraVar.a(z, z2).b(i2);
        fw5 fw5Var = (fw5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            ivg.a(obtain, b);
            fw5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
