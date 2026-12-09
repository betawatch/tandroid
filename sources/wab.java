// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wab extends gf9 {
    public int c;
    public final /* synthetic */ ebb d;

    public wab(ebb ebbVar) {
        this.d = ebbVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 1;
    }

    @Override // mf9
    public final int b() {
        ebb ebbVar = this.d;
        bbb[] bbbVarArr = ebbVar.h3;
        int length = (bbbVarArr == null ? 0 : bbbVarArr.length) + 1;
        if (length != this.c) {
            uy8 uy8Var = ebbVar.u3;
            if (uy8Var != null) {
                uy8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // mf9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        ebb ebbVar;
        bbb[] bbbVarArr;
        if (ig9Var.f != 1 || (bbbVarArr = (ebbVar = this.d).h3) == null) {
            return;
        }
        int i2 = i - 1;
        bbb bbbVar = bbbVarArr[i2];
        final abb abbVar = (abb) ig9Var.a;
        boolean z = ebbVar.v3 == i2;
        abbVar.getClass();
        if (!TextUtils.isEmpty(bbbVar.d)) {
            abbVar.setContentDescription(bbbVar.d);
        } else if (TextUtils.isEmpty(bbbVar.a)) {
            abbVar.setContentDescription(null);
        } else {
            abbVar.setContentDescription(bbbVar.a);
        }
        ValueAnimator valueAnimator = abbVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            abbVar.H = null;
        }
        abbVar.setImageResource(0);
        abbVar.a();
        final boolean I1 = abbVar.I.I1();
        abbVar.x = false;
        abbVar.E = 1.0f;
        qm.g(njc.t0).b(bbbVar.c, new nm() { // from class: yab
            @Override // nm
            public final void a(TLRPC.Document document) {
                boolean z2 = !I1;
                abb abbVar2 = abb.this;
                abbVar2.setOnlyLastFrame(z2);
                abbVar2.g(24, 24, document);
                abbVar2.d();
            }
        });
        bm.g3(new n7b((Object) abbVar, (byte) 4), 60L);
        abbVar.l(z, false);
        abbVar.setAlpha(ebbVar.x3);
        abbVar.setScaleX(ebbVar.x3);
        abbVar.setScaleY(ebbVar.x3);
        abbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        abb abbVar;
        ebb ebbVar = this.d;
        if (i == 0) {
            uy8 uy8Var = new uy8((byte) 11, ebbVar.getContext(), this);
            ebbVar.u3 = uy8Var;
            abbVar = uy8Var;
        } else {
            abbVar = new abb(ebbVar, ebbVar.getContext());
        }
        return new re9(abbVar);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        if (ig9Var.f == 1) {
            abb abbVar = (abb) ig9Var.a;
            abbVar.l(this.d.v3 == ig9Var.b() - 1, false);
            abbVar.j();
        }
    }
}
