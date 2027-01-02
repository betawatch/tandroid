// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wh1 extends d1a {
    public final /* synthetic */ byte i2;
    public final /* synthetic */ Object j2;
    public final /* synthetic */ Object k2;
    public final /* synthetic */ Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh1(j43 j43Var, e eVar, Context context, int i, boolean z, ave aveVar, o59 o59Var, e eVar2) {
        super(eVar, context, false, null, i, z, aveVar, 16);
        this.i2 = (byte) 1;
        this.l2 = j43Var;
        this.j2 = o59Var;
        this.k2 = eVar2;
    }

    @Override // d1a
    public final long getDialogId() {
        switch (this.i2) {
            case 0:
                return ((mi1) this.l2).a;
            default:
                return super.getDialogId();
        }
    }

    @Override // d1a
    public final float getScrimDrawableTranslationY() {
        switch (this.i2) {
            case 0:
            case 2:
            case 3:
                return 0.0f;
            case 1:
            default:
                return super.getScrimDrawableTranslationY();
        }
    }

    @Override // d1a
    public final void k() {
        switch (this.i2) {
            case 1:
                ((j43) this.l2).a.invalidate();
                break;
        }
    }

    @Override // d1a
    public final void n(View view, Long l, dsb dsbVar, kxc kxcVar, Integer num) {
        int i;
        byte b = this.i2;
        Object obj = this.k2;
        Object obj2 = this.j2;
        Object obj3 = this.l2;
        switch (b) {
            case 0:
                ((uh1) obj2).a(Long.valueOf(l != null ? l.longValue() : 0L), num, kxcVar);
                u0a u0aVar = ((u0a[]) obj)[0];
                if (u0aVar != null) {
                    ((mi1) obj3).U = null;
                    u0aVar.dismiss();
                    break;
                }
                break;
            case 1:
                o59 o59Var = (o59) obj2;
                ey9 ey9Var = ((j43) obj3).c;
                e eVar = (e) obj;
                if (eVar != null && !o59Var.E0 && o59Var.getWindowType() != 13 && !yhf.h(eVar.getCurrentAccount()).p()) {
                    try {
                        ey9Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new d41(ey9Var, null).r(dsbVar, pm.X2(md6.M0(2131743212, null)), md6.M0(2131746566, null), new w82(this, (byte) 27)).j();
                    break;
                } else if (l != null || dsbVar != null) {
                    if (dsbVar != null) {
                        en.g(yhf.w0).e(dsbVar);
                    }
                    long longValue = l == null ? dsbVar.id : l.longValue();
                    a69 a69Var = new a69();
                    a69Var.g = longValue;
                    a69Var.h = longValue;
                    o59Var.i(view, a69Var, false);
                    pm.x1(ey9Var);
                    break;
                }
                break;
            case 2:
                v68 v68Var = (v68) obj3;
                if (kxcVar != null) {
                    if (v68Var.q0) {
                        v68Var.s = null;
                        v68Var.r = rd7.q0(kxcVar);
                    } else {
                        amc amcVar = kxcVar.peer_color;
                        if (amcVar instanceof dmc) {
                            v68Var.s = (dmc) amcVar;
                            v68Var.r = null;
                        }
                    }
                    v68Var.M = null;
                    v68Var.h = -1;
                } else {
                    v68Var.n = l != null ? l.longValue() : 0L;
                    v68Var.r = null;
                    v68Var.s = null;
                    v68Var.M = null;
                }
                ((u68) obj2).b(true);
                v68Var.j(true);
                v68Var.i();
                v68Var.f(true);
                u0a u0aVar2 = ((u0a[]) obj)[0];
                if (u0aVar2 != null) {
                    v68Var.s0 = null;
                    u0aVar2.dismiss();
                    break;
                }
                break;
            case 3:
                ((pa7) obj2).a(l, num);
                u0a u0aVar3 = ((u0a[]) obj)[0];
                if (u0aVar3 != null) {
                    ((PremiumPreviewFragment) obj3).y0 = null;
                    u0aVar3.dismiss();
                    break;
                }
                break;
            default:
                r59 r59Var = (r59) obj3;
                if (l != null) {
                    i = ((e) r59Var).currentAccount;
                    ut6.e0(i).e2("animated_" + l);
                    ((q59) obj2).a(true);
                    u0a u0aVar4 = ((u0a[]) obj)[0];
                    if (u0aVar4 != null) {
                        r59Var.n = null;
                        u0aVar4.dismiss();
                        break;
                    }
                }
                break;
        }
    }

    @Override // d1a
    public final void o() {
        switch (this.i2) {
            case 1:
                o59 o59Var = (o59) this.j2;
                j43 j43Var = (j43) this.l2;
                if (!j43Var.w) {
                    j43Var.w = true;
                    if (!j43Var.d) {
                        j43Var.b.updateViewLayout(j43Var.c, j43Var.b(true));
                    }
                    e eVar = (e) this.k2;
                    if (eVar instanceof ku1) {
                        ((ku1) eVar).pa();
                    }
                    if (o59Var.getDelegate() != null) {
                        o59Var.getDelegate().b0();
                        break;
                    }
                }
                break;
        }
    }

    @Override // d1a
    public final void p(n0a n0aVar, a69 a69Var) {
        int i;
        byte b = this.i2;
        Object obj = this.j2;
        Object obj2 = this.l2;
        switch (b) {
            case 1:
                ((o59) obj).i(n0aVar, a69Var, false);
                pm.x1(((j43) obj2).c);
                break;
            case 4:
                r59 r59Var = (r59) obj2;
                i = ((e) r59Var).currentAccount;
                ut6.e0(i).e2(a69Var.f);
                ((q59) obj).a(true);
                u0a u0aVar = ((u0a[]) this.k2)[0];
                if (u0aVar != null) {
                    r59Var.n = null;
                    u0aVar.dismiss();
                    break;
                }
                break;
        }
    }

    @Override // d1a
    public final boolean s() {
        switch (this.i2) {
            case 1:
                o59 o59Var = (o59) this.j2;
                if (o59Var.getDelegate() != null) {
                    return o59Var.getDelegate().b0();
                }
                return false;
            default:
                return super.s();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh1(Object obj, e eVar, Context context, Integer num, int i, ave aveVar, int i2, int i3, Object obj2, u0a[] u0aVarArr, byte b) {
        super(eVar, context, true, num, i, true, aveVar, i2, i3);
        this.i2 = b;
        this.l2 = obj;
        this.j2 = obj2;
        this.k2 = u0aVarArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh1(r59 r59Var, r59 r59Var2, Activity activity, Integer num, q59 q59Var, u0a[] u0aVarArr) {
        super(r59Var2, activity, false, num, 2, null);
        this.i2 = (byte) 4;
        this.l2 = r59Var;
        this.j2 = q59Var;
        this.k2 = u0aVarArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh1(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, ave aveVar, int i2, pa7 pa7Var, u0a[] u0aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, aveVar, i2);
        this.i2 = (byte) 3;
        this.l2 = premiumPreviewFragment;
        this.j2 = pa7Var;
        this.k2 = u0aVarArr;
    }
}
