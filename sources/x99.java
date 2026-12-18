// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x99 extends b66 {
    public final /* synthetic */ mxa e;
    public final /* synthetic */ aa9 f;

    public x99(aa9 aa9Var, mxa mxaVar) {
        this.f = aa9Var;
        this.e = mxaVar;
    }

    public static TL_stars.SavedStarGift v(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof o75) {
            return ((o75) view).getSavedGift();
        }
        return null;
    }

    @Override // b66
    public final void a(RecyclerView recyclerView, co9 co9Var) {
        super.a(recyclerView, co9Var);
        co9Var.a.setPressed(false);
    }

    @Override // b66
    public final int f(RecyclerView recyclerView, co9 co9Var) {
        return u(v(co9Var)) ? b66.m(15, 0) : b66.m(0, 0);
    }

    @Override // b66
    public final boolean k() {
        return this.f.h;
    }

    @Override // b66
    public final boolean l() {
        return this.f.h;
    }

    @Override // b66
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        ga9 ga9Var;
        aa9 aa9Var = this.f;
        za zaVar = aa9Var.f;
        if (aa9Var.e == null || !aa9Var.h || !u(v(co9Var)) || !u(v(co9Var2))) {
            return false;
        }
        int b = co9Var.b();
        int b2 = co9Var2.b();
        int indexOf = aa9Var.e.l.indexOf(v(co9Var));
        int indexOf2 = aa9Var.e.l.indexOf(v(co9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = aa9Var.d;
        reb rebVar = aa9Var.e;
        mxa mxaVar = this.e;
        if (z) {
            rebVar.o(indexOf, indexOf2);
            mxaVar.e.o(aa9Var.e.d);
        } else {
            if (rebVar.q == null) {
                rebVar.q = rebVar.i();
            }
            rebVar.o(indexOf, indexOf2);
        }
        zaVar.k3.j(b, b2);
        zaVar.k3.T();
        if (aa9Var.d) {
            HashMap hashMap = ea9.d0;
            mxaVar.f(true);
        }
        e eVar = mxaVar.a;
        if ((eVar instanceof ProfileActivity) && (ga9Var = ((ProfileActivity) eVar).z0) != null) {
            ga9Var.c();
        }
        return true;
    }

    @Override // b66
    public final void q(co9 co9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.O0(false);
            }
            if (co9Var != null) {
                co9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        aa9 aa9Var = this.f;
        if (!aa9Var.h) {
            return false;
        }
        if (aa9Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // b66
    public final void r(co9 co9Var) {
    }
}
