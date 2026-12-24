// default package

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class v67 implements f47 {
    public final dr5 a;
    public final int b;

    public v67(dr5 dr5Var, int i) {
        this.a = dr5Var;
        this.b = i;
    }

    @Override // f47
    public final void a(int i, lka lkaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = lkaVar.a();
        cr5 cr5Var = (cr5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h3f.a(obtain, a);
            h3f.a(obtain, bundle);
            cr5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // f47
    public final void b(int i) {
        cr5 cr5Var = (cr5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            cr5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // f47
    public final void c(int i, int i2, int i3) {
        cr5 cr5Var = (cr5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            cr5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // f47
    public final void d(int i, y96 y96Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(y96.d, y96Var.a);
        bundle.putLong(y96.e, y96Var.b);
        bundle.putBundle(y96.g, y96Var.c.a());
        bundle.putInt(y96.f, 4);
        cr5 cr5Var = (cr5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h3f.a(obtain, bundle);
            cr5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // f47
    public final void e() {
        hdf.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != v67.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((v67) obj).a.asBinder());
    }

    @Override // f47
    public final void f(int i, mq8 mq8Var) {
        Bundle b = mq8Var.b();
        cr5 cr5Var = (cr5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h3f.a(obtain, b);
            cr5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // f47
    public final void g(int i, mla mlaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(mla.e, mlaVar.a);
        bundle.putBundle(mla.f, mlaVar.b);
        bundle.putLong(mla.g, mlaVar.c);
        xka xkaVar = mlaVar.d;
        if (xkaVar != null) {
            bundle.putBundle(mla.h, xkaVar.a());
        }
        cr5 cr5Var = (cr5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h3f.a(obtain, bundle);
            cr5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // f47
    public final void h(int i, xq8 xq8Var, mq8 mq8Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        uaf.p(i2 != 0);
        ?? r3 = (z || !mq8Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !mq8Var.a(30);
        dr5 dr5Var = this.a;
        if (i2 < 2) {
            Bundle f = xq8Var.e(mq8Var, z, true).f(i2);
            cr5 cr5Var = (cr5) dr5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                h3f.a(obtain, f);
                obtain.writeInt(r3);
                cr5Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = xq8Var.e(mq8Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(wq8.a, r3);
        bundle.putBoolean(wq8.b, z3);
        cr5 cr5Var2 = (cr5) dr5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h3f.a(obtain, f2);
            h3f.a(obtain, bundle);
            cr5Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override // f47
    public final void i(int i, hla hlaVar, boolean z, boolean z2, int i2) {
        Bundle b = hlaVar.a(z, z2).b(i2);
        cr5 cr5Var = (cr5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            h3f.a(obtain, b);
            cr5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
