// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zn0 extends dqc {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public zn0(b7c b7cVar) {
        this.a = (byte) 9;
        this.c = b7cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new y6c(0));
        y6c y6cVar = new y6c(2);
        y6cVar.b = (byte) 0;
        arrayList.add(y6cVar);
        y6c y6cVar2 = new y6c(2);
        y6cVar2.b = (byte) 1;
        arrayList.add(y6cVar2);
        y6c y6cVar3 = new y6c(2);
        y6cVar3.b = (byte) 2;
        arrayList.add(y6cVar3);
        y6c y6cVar4 = new y6c(2);
        y6cVar4.b = (byte) 3;
        arrayList.add(y6cVar4);
        y6c y6cVar5 = new y6c(2);
        y6cVar5.b = (byte) 4;
        arrayList.add(y6cVar5);
    }

    @Override // dqc
    public final void b(View view, int i, int i2) {
        e15 e15Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                es0 es0Var = (es0) view;
                zma zmaVar = (zma) obj;
                zcb zcbVar = i == 0 ? zmaVar.e : (zcb) zmaVar.f.get(i - 1);
                zcbVar.H(null);
                es0Var.setList(zcbVar);
                es0Var.setVisibleHeight(zmaVar.w);
                break;
            case 2:
                if (view instanceof jw1) {
                    ((jw1) view).a.sd(((bw1) obj).J3);
                }
                WeakHashMap weakHashMap = zoc.a;
                poc.c(view);
                break;
            case 3:
                lr7 lr7Var = (lr7) obj;
                hr7[] hr7VarArr = lr7Var.b;
                hr7VarArr[i].g.g3.O(false);
                hr7 hr7Var = hr7VarArr[i];
                if (!hr7Var.t) {
                    boolean z = hr7Var.B;
                    if (z) {
                        lr7Var.n1(i, false);
                    } else if ((i == 0 || i == 1) && !hr7Var.A && !z && !lr7Var.h) {
                        hr7Var.A = true;
                        ak7 messagesStorage = lr7Var.getMessagesStorage();
                        messagesStorage.a.b(new na5((Object) messagesStorage, i, (Object) new h71((Object) lr7Var, (Object) hr7Var, i, (byte) 3), (byte) 15));
                    }
                }
                lr7Var.W1(i, false);
                break;
            case 4:
                break;
            case 5:
                ((ci9) view).a(i2);
                break;
            case 6:
                yk3 yk3Var = (yk3) obj;
                yk3Var.O(view, i, yk3Var.N0, true);
                break;
            case 7:
                d2b d2bVar = (d2b) obj;
                if (i2 == 0) {
                    d2bVar.m2(false);
                    e15Var = d2bVar.T1;
                    if (e15Var == null) {
                    }
                } else if (i2 == 2) {
                    d2bVar.m2(true);
                    e15Var = d2bVar.U1;
                    if (e15Var == null) {
                    }
                }
                q0b q0bVar = e15Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                pl.D2(q0bVar);
                frameLayout.addView(q0bVar);
                break;
            case 8:
                break;
            case 9:
                b7c b7cVar = (b7c) obj;
                b7cVar.L(view, i, b7cVar.e0, true);
                break;
            case 10:
                ypc ypcVar = (ypc) obj;
                SparseArray sparseArray = ypcVar.a;
                wpc wpcVar = (wpc) sparseArray.get(i);
                if (wpcVar != null) {
                    eVar = wpcVar.a;
                } else {
                    e a0 = ypcVar.a0(i);
                    wpc wpcVar2 = new wpc(a0);
                    sparseArray.put(i, wpcVar2);
                    eVar = a0;
                    wpcVar = wpcVar2;
                }
                if (!wpcVar.b) {
                    eVar.onFragmentCreate();
                    wpcVar.b = true;
                }
                eVar.setParentLayout(ypcVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(ypcVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(ypcVar.n, ypcVar.r, ypcVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                pl.D2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    jwb.h(lvb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, j0f.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    pl.D2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = zoc.a;
                poc.c(frameLayout2);
                ypcVar.checkSystemBarColors();
                ypcVar.Z();
                break;
            default:
                pyc.g1((fhc) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dqc
    public final View d(int i) {
        hvb hvbVar;
        hvb hvbVar2;
        q0b q0bVar;
        ek4 ek4Var;
        int i2;
        int i3;
        int i4;
        hvb hvbVar3;
        n25 n25Var;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return i == 0 ? ((yo0) obj2).b : ((l9a) obj).b;
            case 1:
                return new es0((zma) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                bw1 bw1Var = (bw1) obj;
                if (i == 0) {
                    return new nv1(bw1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", bw1Var.J3);
                js1 js1Var = new js1(context, bw1Var.getParentLayout(), bundle, (byte) 0);
                js1Var.h = false;
                iw1 iw1Var = js1Var.a;
                iw1Var.N.a = bw1Var.N;
                iw1Var.Ba = bw1Var.Da;
                iw1Var.Ca = bw1Var;
                iw1Var.p9 = new qt9((Object) this, (byte) 16);
                return js1Var;
            case 3:
                lr7 lr7Var = (lr7) obj;
                hr7 hr7Var = lr7Var.b[i];
                Context context2 = (Context) obj2;
                hr7Var.g = lr7Var.z0(context2, i);
                hr7Var.h = null;
                gr7 gr7Var = hr7Var.g;
                hvbVar = ((e) lr7Var).resourceProvider;
                zq7 zq7Var = new zq7(this, (Context) obj2, gr7Var, hvbVar, new yi7(this, i, b2), i);
                hr7Var.i = zq7Var;
                jm0 jm0Var = lr7Var.getBaseSimpleGlass().c;
                hvbVar2 = ((e) lr7Var).resourceProvider;
                mm0 r = x1e.r(hvbVar2);
                FrameLayout frameLayout = zq7Var.d;
                frameLayout.setElevation(0.0f);
                hm0 c = jm0Var.c(frameLayout, null, false);
                c.q(r);
                c.s(pl.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                zq7Var.setClipChildren(false);
                zq7Var.setClipToPadding(false);
                lr7Var.A0(context2, i);
                hr7Var.i.addView(hr7Var.j, j0f.e(-2, 60, 49));
                lr7Var.X1(i);
                return hr7Var.i;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new is7(this, (byte) 23));
                return frameLayout2;
            case 5:
                return new ci9((di9) obj, (Context) obj2);
            case 6:
                yk3 yk3Var = (yk3) obj;
                rl3 rl3Var = yk3Var.M0;
                if (i == 1) {
                    return yk3Var.a0;
                }
                if (i == 3) {
                    return yk3Var.i0;
                }
                if (i == 4) {
                    return yk3Var.n0;
                }
                if (i == 5) {
                    return yk3Var.u0;
                }
                byte b5 = 8;
                if (i == 2) {
                    r2a r2aVar = new r2a(yk3Var.K0, rl3Var);
                    yk3Var.J0 = r2aVar;
                    r2aVar.b(yk3Var.X0, yk3Var.Y0, false);
                    yk3Var.J0.b.setClipToPadding(false);
                    yk3Var.J0.b.j(new e4a(this, b4));
                    yk3Var.J0.b.H0(new ax9(yk3Var, b5));
                    yk3Var.J0.setUiCallback(yk3Var);
                    return yk3Var.J0;
                }
                if (i == 6) {
                    return yk3Var.s0;
                }
                ek4 ek4Var2 = new ek4(rl3Var);
                ek4Var2.setChatPreviewDelegate(yk3Var.S0);
                ek4Var2.setUiCallback(yk3Var);
                ek4Var2.j(yk3Var.X0, yk3Var.Y0, false);
                jm0 jm0Var2 = yk3Var.a1;
                if (jm0Var2 != null) {
                    ek4Var2.setBlurredBackgroundDrawableFactory(jm0Var2);
                }
                su suVar = ek4Var2.b;
                suVar.setClipToPadding(false);
                suVar.j(new e4a(this, b3));
                suVar.H0(new ax9(yk3Var, b5));
                return ek4Var2;
            case 7:
                d2b d2bVar = (d2b) obj;
                if (i == 0) {
                    d2bVar.m2(false);
                    e15 e15Var = d2bVar.T1;
                    if (e15Var == null) {
                        return null;
                    }
                    q0bVar = e15Var.P1;
                } else if (i == 1) {
                    q0bVar = d2bVar.P1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    d2bVar.m2(true);
                    e15 e15Var2 = d2bVar.U1;
                    if (e15Var2 == null) {
                        return null;
                    }
                    q0bVar = e15Var2.P1;
                }
                pl.D2(q0bVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(q0bVar, j0f.e(-1, -1, rt7.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new dya(this, (byte) 20));
                return frameLayout4;
            case 9:
                b7c b7cVar = (b7c) obj;
                f7c f7cVar = b7cVar.w0;
                if (i == 1) {
                    return b7cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) f7cVar).currentAccount;
                    r2a r2aVar2 = new r2a(i2, f7cVar);
                    r2aVar2.b.j(new a7c(b4));
                    r2aVar2.setUiCallback(b7cVar);
                    ek4Var = r2aVar2;
                } else {
                    ek4 ek4Var3 = new ek4(f7cVar);
                    ek4Var3.setChatPreviewDelegate(b7cVar.u0);
                    ek4Var3.setUiCallback(b7cVar);
                    ek4Var3.b.j(new a7c(b3));
                    ek4Var = ek4Var3;
                }
                return ek4Var;
            case 10:
                return new yx8((Context) obj2, (byte) 22);
            default:
                pyc pycVar = (pyc) obj;
                fhc[] fhcVarArr = pycVar.z0;
                fhc fhcVar = fhcVarArr[i];
                if (fhcVar != null) {
                    return fhcVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) pycVar).currentAccount;
                i4 = ((e) pycVar).classGuid;
                d0 d0Var = new d0(this, i, b3);
                xwc xwcVar = new xwc(pycVar);
                xwc xwcVar2 = new xwc(pycVar);
                hvbVar3 = ((e) pycVar).resourceProvider;
                h54 h54Var = new h54(context3, i3, i4, false, d0Var, xwcVar, xwcVar2, hvbVar3, i == 1 ? 3 : -1, 1);
                fhcVarArr[i] = h54Var;
                pycVar.h1(i);
                n25Var = ((e) pycVar).glassEngine;
                n25Var.b(h54Var);
                h54Var.setFocusableInTouchMode(false);
                h54Var.setClipChildren(false);
                h54Var.setClipToPadding(false);
                if (i == 0) {
                    h54Var.x1();
                } else {
                    h54Var.setSelectorType(9);
                    h54Var.setSelectorDrawableColor(0);
                }
                h54Var.g3.r = false;
                h54Var.j(new zcc(this, i));
                fhcVarArr[i] = h54Var;
                return h54Var;
        }
    }

    @Override // dqc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((zma) obj2).f.size() + 1;
            case 2:
                return 3;
            case 3:
            case 4:
                return 2;
            case 5:
                return 5;
            case 6:
                return ((ArrayList) obj).size();
            case 7:
                d2b d2bVar = (d2b) obj2;
                return (d2bVar.w1(true) ? 1 : 0) + (d2bVar.w1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((pyc) obj2).l0 ? 2 : 1;
        }
    }

    @Override // dqc
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((zcb) ((zma) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // dqc
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? ag6.M0(2131746384, null) : dbc.G0(((zcb) ((zma) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? ag6.M0(2131745381, null) : ag6.M0(2131745384, null) : ag6.M0(2131745410, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((f4a) arrayList.get(i)).a == 0) {
                    return ag6.M0(2131745495, null);
                }
                if (((f4a) arrayList.get(i)).a == 1) {
                    return ag6.M0(2131752215, null);
                }
                if (((f4a) arrayList.get(i)).a == 4) {
                    return ag6.M0(2131754163, null);
                }
                if (((f4a) arrayList.get(i)).a == 6) {
                    return ag6.M0(2131745405, null);
                }
                if (((f4a) arrayList.get(i)).a == 2) {
                    return ag6.M0(2131751300, null);
                }
                if (((f4a) arrayList.get(i)).a == 5) {
                    return ag6.M0(2131746258, null);
                }
                vk4 vk4Var = xk4.k3[((f4a) arrayList.get(i)).b];
                String str = vk4Var.c;
                return str != null ? str : ag6.M0(vk4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((y6c) arrayList2.get(i)).a == 0) {
                    return ag6.M0(2131745428, null);
                }
                if (((y6c) arrayList2.get(i)).a == 1) {
                    return ag6.M0(2131751300, null);
                }
                vk4 vk4Var2 = xk4.k3[((y6c) arrayList2.get(i)).b];
                String str2 = vk4Var2.c;
                return str2 != null ? str2 : ag6.M0(vk4Var2.b, null);
            case 11:
                return ag6.M0(i == 0 ? 2131742495 : 2131742762, null);
            default:
                return super.g(i);
        }
    }

    @Override // dqc
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 2:
            case 3:
                return i;
            case 1:
            case 4:
            case 8:
            case 10:
            default:
                return super.h(i);
            case 5:
                return i != 0 ? 1 : 0;
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((f4a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((f4a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((f4a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((f4a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((f4a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((f4a) arrayList.get(i)).a != 6) {
                    return ((f4a) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((d2b) this.c).w1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((y6c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((y6c) arrayList2.get(i)).a != 1) {
                    return ((y6c) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new f4a(0));
        yk3 yk3Var = (yk3) this.c;
        if (yk3Var.W0 == 0) {
            if (yk3Var.t0) {
                arrayList.add(new f4a(5));
            }
            arrayList.add(new f4a(1));
            arrayList.add(new f4a(4));
            arrayList.add(new f4a(6));
            if (yk3Var.R0) {
                return;
            }
            f4a f4aVar = new f4a(3);
            f4aVar.b = (byte) 0;
            arrayList.add(f4aVar);
            jk3 jk3Var = yk3Var.d1.H3;
            if (jk3Var == null || !jk3Var.c()) {
                arrayList.add(new f4a(2));
            }
            f4a f4aVar2 = new f4a(3);
            f4aVar2.b = (byte) 1;
            arrayList.add(f4aVar2);
            f4a f4aVar3 = new f4a(3);
            f4aVar3.b = (byte) 2;
            arrayList.add(f4aVar3);
            f4a f4aVar4 = new f4a(3);
            f4aVar4.b = (byte) 3;
            arrayList.add(f4aVar4);
            f4a f4aVar5 = new f4a(3);
            f4aVar5.b = (byte) 4;
            arrayList.add(f4aVar5);
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public zn0(yo0 yo0Var, l9a l9aVar) {
        this.a = (byte) 0;
        this.b = yo0Var;
        this.c = l9aVar;
    }

    public zn0(yk3 yk3Var) {
        this.a = (byte) 6;
        this.c = yk3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ zn0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
