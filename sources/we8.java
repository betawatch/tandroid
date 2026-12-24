// default package

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class we8 {
    public static final e36 a = new e36("UNDEFINED", (byte) 2);
    public static final e36 b = new e36("REUSABLE_CLAIMED", (byte) 2);

    public static yzc a(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(we8.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable("a");
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).a;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final void b(x13 x13Var, Object obj) {
        if (!(x13Var instanceof uv3)) {
            x13Var.resumeWith(obj);
            return;
        }
        uv3 uv3Var = (uv3) x13Var;
        n23 n23Var = uv3Var.d;
        y13 y13Var = uv3Var.e;
        Throwable a2 = uv9.a(obj);
        Object ru2Var = a2 == null ? obj : new ru2(a2, false);
        if (n23Var.e(y13Var.getContext())) {
            uv3Var.f = ru2Var;
            uv3Var.c = 1;
            n23Var.d(y13Var.getContext(), uv3Var);
            return;
        }
        bc4 a3 = vbc.a();
        if (a3.c >= 4294967296L) {
            uv3Var.f = ru2Var;
            uv3Var.c = 1;
            lu luVar = a3.e;
            if (luVar == null) {
                luVar = new lu();
                a3.e = luVar;
            }
            luVar.addLast(uv3Var);
            return;
        }
        a3.j(true);
        try {
            h86 h86Var = (h86) y13Var.getContext().get(nu7.b);
            if (h86Var == null || h86Var.isActive()) {
                Object obj2 = uv3Var.h;
                k23 context = y13Var.getContext();
                Object c = g6e.c(context, obj2);
                euc c2 = c != g6e.a ? z2f.c(y13Var, context, c) : null;
                try {
                    y13Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        g6e.a(context, c);
                    }
                }
            } else {
                uv3Var.resumeWith(jmf.a(h86Var.getCancellationException()));
            }
            while (a3.m()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
