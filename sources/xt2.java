// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xt2 extends bu2 {
    public final boolean d;
    public final int e;
    public volatile boolean f;

    public xt2(int i, String str, boolean z) {
        super(str);
        this.d = z;
        this.e = i;
        this.f = z;
    }

    @Override // bu2
    public final boolean b(SharedPreferences.Editor editor, pcc pccVar) {
        boolean z;
        if (!(pccVar instanceof rcc) || (z = ((rcc) pccVar).value) == this.f) {
            return false;
        }
        this.f = z;
        editor.putBoolean(e(), z);
        return true;
    }

    @Override // bu2
    public final boolean c(SharedPreferences.Editor editor) {
        if (this.e != 2) {
            return false;
        }
        boolean z = this.f;
        boolean z2 = this.d;
        if (z == z2) {
            return false;
        }
        this.f = z2;
        editor.remove(e());
        return true;
    }

    @Override // bu2
    public final void d(SharedPreferences sharedPreferences) {
        try {
            this.f = sharedPreferences.getBoolean(e(), this.d);
        } catch (ClassCastException e) {
            ug4.g(e, true);
            this.f = this.d;
        }
    }

    public final boolean f() {
        return this.f;
    }

    public final String toString() {
        return this.a + "=" + this.f;
    }
}
