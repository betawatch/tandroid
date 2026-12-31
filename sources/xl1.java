// default package

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl1 implements ka2, te, ni7, ou5, su5, h89, vrf, f35, pz1, e61, f61, ResultCallback, gg5, mu2, hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;

    public /* synthetic */ xl1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override // vrf
    public final void a(View view, RectF rectF) {
        wu1 wu1Var = this.b;
        wu1Var.m1.e0(rectF.top - wu1Var.q1.getBackgroundTranslationY(), rectF.left, 0.0f, wu1Var.q1.getBackgroundSizeY());
    }

    @Override // mu2
    public final void b() {
        wu1 wu1Var = this.b;
        if (wu1Var.R3 != null || wu1Var.getParentActivity() == null) {
            return;
        }
        wu1Var.o6();
        wu1Var.R3.m(wu1Var.q6, wu1Var.f, 8);
    }

    @Override // ka2
    public final void c(TLRPC.Document document) {
        this.b.D8(document);
    }

    @Override // h89
    public final void d(ArrayList arrayList) {
        switch (this.a) {
            case 10:
                wu1 wu1Var = this.b;
                if (wu1Var.getParentActivity() != null && wu1Var.getParentActivity() != null) {
                    iq1 iq1Var = new iq1(wu1Var, wu1Var, wu1Var.getParentActivity(), wu1Var.Na, arrayList, (byte) 2);
                    boolean g8 = wu1Var.g8();
                    iq1Var.j0 = g8;
                    iq1Var.h = g8;
                    iq1Var.q0 = false;
                    wu1Var.T5(false);
                    wu1Var.showDialog(iq1Var);
                    break;
                }
                break;
            default:
                wu1 wu1Var2 = this.b;
                if (wu1Var2.getParentActivity() != null && wu1Var2.getParentActivity() != null) {
                    iq1 iq1Var2 = new iq1(wu1Var2, wu1Var2, wu1Var2.getParentActivity(), wu1Var2.Na, arrayList, (byte) 0);
                    boolean g82 = wu1Var2.g8();
                    iq1Var2.j0 = g82;
                    iq1Var2.h = g82;
                    iq1Var2.q0 = false;
                    wu1Var2.T5(false);
                    wu1Var2.showDialog(iq1Var2);
                    break;
                }
                break;
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        wu1 wu1Var = this.b;
        boolean z = false;
        if (wu1Var.getParentActivity() != null) {
            d57 adapter = wu1Var.b2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                d57 adapter2 = wu1Var.b2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = wu1Var.b2.getAdapter().J(i - 1);
                if (J instanceof a57) {
                    a57 a57Var = (a57) J;
                    if (wu1Var.b2.getAdapter().N != null && bff.h) {
                        wu1Var.e0.setFieldText("");
                        xr1 xr1Var = wu1Var.e0;
                        String str = a57Var.a;
                        iqb iqbVar = wu1Var.e;
                        if (iqbVar != null && iqbVar.megagroup) {
                            z = true;
                        }
                        xr1Var.S1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (wu1Var.b2.getAdapter().N == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var.Na, wu1Var.getParentActivity());
                        String M0 = rf6.M0(R.string.AppName, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131751985, null);
                        alertDialog$Builder.j(rf6.M0(2131752022, null), new xl1(wu1Var, (byte) 26));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        wu1Var.showDialog(bfVar);
                        return true;
                    }
                    if (bff.h) {
                        wu1Var.e0.setFieldText("");
                        xr1 xr1Var2 = wu1Var.e0;
                        String str2 = (String) J;
                        iqb iqbVar2 = wu1Var.e;
                        if (iqbVar2 != null && iqbVar2.megagroup) {
                            z = true;
                        }
                        xr1Var2.S1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // gg5
    public final void g(int i, ArrayList arrayList) {
        wu1 wu1Var = this.b;
        wu1Var.getMessagesController().l(wu1Var.e, wu1Var, arrayList, i, null, null, null);
        wu1Var.getMessagesController().j2(wu1Var.q6, wu1Var.f, wu1Var.e);
        wu1Var.Ud(true);
        wu1Var.rd(true);
    }

    @Override // e61
    public final void h(int i) {
        wu1 wu1Var = this.b;
        byte b = 1;
        if (i == 1) {
            wu1Var.ua();
            return;
        }
        if (i == 2) {
            wu1Var.ha();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            wu1Var.W4 = true;
            wu1Var.getMessagesController().z1(wu1Var.q6, wu1Var.b(), wu1Var.E1, true, new in1(wu1Var, b2));
            return;
        }
        if (i == 4) {
            wu1Var.W4 = true;
            wu1Var.getMessagesController().z1(wu1Var.q6, wu1Var.b(), wu1Var.F1, false, new in1(wu1Var, b));
            return;
        }
        if (i == 6) {
            wu1Var.G7(true);
            return;
        }
        if (i == 5) {
            wu1Var.G7(false);
        } else if (i == 0) {
            l51 l51Var = wu1Var.c2;
            if (l51Var != null) {
                l51Var.U0(0, null);
            }
            wu1Var.xa();
        }
    }

    @Override // pz1
    public final void j(boolean z, boolean z2) {
        wu1 wu1Var = this.b;
        wu1Var.f1.j(wu1Var.Oa.f(), z, z2);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        e14 e14Var = (e14) obj;
        wu1 wu1Var = this.b;
        uu1 uu1Var = wu1Var.Na;
        uu1Var.s(e14Var, uu1Var.g, wu1Var.m6 != 0, null, false);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 1:
                d87 d87Var = wu1Var.C5;
                if (d87Var != null) {
                    d87Var.d(null, wu1Var.q6);
                }
                wu1Var.L6();
                break;
            case 2:
                wu1Var.Ca(1);
                break;
            case 3:
                wu1Var.getMessagesController().y5(null, wu1Var.f.id);
                break;
            case 5:
                wu1Var.finishFragment();
                break;
            case 6:
                bs1 bs1Var = wu1Var.I0;
                if (bs1Var != null) {
                    bs1Var.callOnClick();
                    break;
                }
                break;
            case 7:
                wu1Var.finishFragment();
                break;
            case 12:
                wu1Var.getLocationController().k(wu1Var.q6);
                break;
            case 14:
                wu1Var.getClass();
                wu1Var.showDialog(new ct1(wu1Var, wu1Var.getParentActivity(), wu1Var, (byte) 0));
                break;
            case 15:
                wu1Var.o6();
                UndoView undoView = wu1Var.R3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 17:
                d87 d87Var2 = wu1Var.C5;
                if (d87Var2 != null && d87Var2.d != null) {
                    wu1Var.Ca(0);
                    break;
                }
                break;
            case 18:
                wu1Var.M7(true);
                break;
            case 25:
                z77 z77Var = (z77) wu1Var.c5.get(Integer.valueOf(wu1Var.e5));
                if (z77Var == null) {
                    z77Var = (z77) wu1Var.L6[0].get(wu1Var.e5);
                }
                wu1Var.bd(z77Var);
                break;
            default:
                d57 adapter = wu1Var.b2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                nw3 nw3Var = adapter.Z;
                if (nw3Var != null) {
                    nw3Var.T(false);
                    break;
                }
                break;
        }
    }

    @Override // f35
    public final void r(int i) {
        this.b.V7(i);
    }

    @Override // ni7
    public final void s(boolean z) {
        wu1 wu1Var = this.b;
        ws7 notificationCenter = wu1Var.getNotificationCenter();
        int i = ws7.s;
        notificationCenter.n(wu1Var, i);
        wu1Var.getNotificationCenter().k(i, new Object[0]);
        wu1Var.finishFragment();
        wu1Var.getNotificationCenter().k(ws7.L2, Long.valueOf(wu1Var.q6), wu1Var.f, wu1Var.e, Boolean.valueOf(z));
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // gg5
    public final void e(s8d s8dVar) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(jxb jxbVar) {
    }
}
