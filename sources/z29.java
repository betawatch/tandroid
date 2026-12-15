// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z29 extends t06 {
    public final /* synthetic */ ipa e;
    public final /* synthetic */ c39 f;

    public z29(c39 c39Var, ipa ipaVar) {
        this.f = c39Var;
        this.e = ipaVar;
    }

    public static TL_stars.SavedStarGift v(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof h35) {
            return ((h35) view).getSavedGift();
        }
        return null;
    }

    @Override // t06
    public final void a(RecyclerView recyclerView, bh9 bh9Var) {
        super.a(recyclerView, bh9Var);
        bh9Var.a.setPressed(false);
    }

    @Override // t06
    public final int f(RecyclerView recyclerView, bh9 bh9Var) {
        return u(v(bh9Var)) ? t06.m(15, 0) : t06.m(0, 0);
    }

    @Override // t06
    public final boolean k() {
        return this.f.h;
    }

    @Override // t06
    public final boolean l() {
        return this.f.h;
    }

    @Override // t06
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        i39 i39Var;
        c39 c39Var = this.f;
        za zaVar = c39Var.f;
        if (c39Var.e == null || !c39Var.h || !u(v(bh9Var)) || !u(v(bh9Var2))) {
            return false;
        }
        int b = bh9Var.b();
        int b2 = bh9Var2.b();
        int indexOf = c39Var.e.l.indexOf(v(bh9Var));
        int indexOf2 = c39Var.e.l.indexOf(v(bh9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = c39Var.d;
        r6b r6bVar = c39Var.e;
        ipa ipaVar = this.e;
        if (z) {
            r6bVar.o(indexOf, indexOf2);
            ipaVar.e.o(c39Var.e.d);
        } else {
            if (r6bVar.q == null) {
                r6bVar.q = r6bVar.i();
            }
            r6bVar.o(indexOf, indexOf2);
        }
        zaVar.h3.j(b, b2);
        zaVar.h3.T();
        if (c39Var.d) {
            HashMap hashMap = g39.a0;
            ipaVar.f(true);
        }
        e eVar = ipaVar.a;
        if ((eVar instanceof ProfileActivity) && (i39Var = ((ProfileActivity) eVar).w0) != null) {
            i39Var.c();
        }
        return true;
    }

    @Override // t06
    public final void q(bh9 bh9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.O0(false);
            }
            if (bh9Var != null) {
                bh9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        c39 c39Var = this.f;
        if (!c39Var.h) {
            return false;
        }
        if (c39Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // t06
    public final void r(bh9 bh9Var) {
    }
}
