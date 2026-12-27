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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wp0 extends ine {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public wp0(d2e d2eVar) {
        this.a = (byte) 9;
        this.c = d2eVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new b2e(0));
        b2e b2eVar = new b2e(2);
        b2eVar.b = (byte) 0;
        arrayList.add(b2eVar);
        b2e b2eVar2 = new b2e(2);
        b2eVar2.b = (byte) 1;
        arrayList.add(b2eVar2);
        b2e b2eVar3 = new b2e(2);
        b2eVar3.b = (byte) 2;
        arrayList.add(b2eVar3);
        b2e b2eVar4 = new b2e(2);
        b2eVar4.b = (byte) 3;
        arrayList.add(b2eVar4);
        b2e b2eVar5 = new b2e(2);
        b2eVar5.b = (byte) 4;
        arrayList.add(b2eVar5);
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        k85 k85Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                yt0 yt0Var = (yt0) view;
                uxa uxaVar = (uxa) obj;
                aob aobVar = i == 0 ? uxaVar.e : (aob) uxaVar.f.get(i - 1);
                aobVar.H(null);
                yt0Var.setList(aobVar);
                yt0Var.setVisibleHeight(uxaVar.w);
                break;
            case 2:
                if (view instanceof zx1) {
                    ((zx1) view).a.Kd(((qx1) obj).N3);
                }
                WeakHashMap weakHashMap = dme.a;
                tle.c(view);
                break;
            case 3:
                k08 k08Var = (k08) obj;
                g08[] g08VarArr = k08Var.b;
                g08VarArr[i].h.j3.O(false);
                g08 g08Var = g08VarArr[i];
                if (!g08Var.u) {
                    boolean z = g08Var.E;
                    if (z) {
                        k08Var.y1(i, false);
                    } else if ((i == 0 || i == 1) && !g08Var.D && !z && !k08Var.h) {
                        g08Var.D = true;
                        ms7 messagesStorage = k08Var.getMessagesStorage();
                        messagesStorage.a.b(new nf5((Object) messagesStorage, i, (Object) new e91((Object) k08Var, (Object) g08Var, i, (byte) 3), (byte) 17));
                    }
                }
                k08Var.j2(i, false);
                break;
            case 4:
                break;
            case 5:
                ((zr9) view).a(i2);
                break;
            case 6:
                fp3 fp3Var = (fp3) obj;
                fp3Var.P(view, i, fp3Var.Q0, true);
                break;
            case 7:
                hdb hdbVar = (hdb) obj;
                if (i2 == 0) {
                    hdbVar.s2(false);
                    k85Var = hdbVar.W1;
                    if (k85Var == null) {
                    }
                } else if (i2 == 2) {
                    hdbVar.s2(true);
                    k85Var = hdbVar.X1;
                    if (k85Var == null) {
                    }
                }
                rbb rbbVar = k85Var.S1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                an.F2(rbbVar);
                frameLayout.addView(rbbVar);
                break;
            case 8:
                break;
            case 9:
                d2e d2eVar = (d2e) obj;
                d2eVar.M(view, i, d2eVar.h0, true);
                break;
            case 10:
                dne dneVar = (dne) obj;
                SparseArray sparseArray = dneVar.a;
                bne bneVar = (bne) sparseArray.get(i);
                if (bneVar != null) {
                    eVar = bneVar.a;
                } else {
                    e i0 = dneVar.i0(i);
                    bne bneVar2 = new bne(i0);
                    sparseArray.put(i, bneVar2);
                    eVar = i0;
                    bneVar = bneVar2;
                }
                if (!bneVar.b) {
                    eVar.onFragmentCreate();
                    bneVar.b = true;
                }
                eVar.setParentLayout(dneVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(dneVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(dneVar.n, dneVar.r, dneVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                an.F2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    hrd.h(fqd.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, hyg.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().O) {
                    an.F2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = dme.a;
                tle.c(frameLayout2);
                dneVar.checkSystemBarColors();
                dneVar.h0();
                break;
            default:
                bwe.r1((qce) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ine
    public final View d(int i) {
        bqd bqdVar;
        bqd bqdVar2;
        rbb rbbVar;
        np4 np4Var;
        int i2;
        int i3;
        int i4;
        bqd bqdVar3;
        da5 da5Var;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 2;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return i == 0 ? ((vq0) obj2).b : ((yja) obj).b;
            case 1:
                return new yt0((uxa) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                qx1 qx1Var = (qx1) obj;
                if (i == 0) {
                    return new cx1(qx1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", qx1Var.N3);
                zt1 zt1Var = new zt1(context, qx1Var.getParentLayout(), bundle, (byte) 0);
                zt1Var.h = false;
                yx1 yx1Var = zt1Var.a;
                yx1Var.R.a = qx1Var.R;
                yx1Var.La = qx1Var.Na;
                yx1Var.Ma = qx1Var;
                yx1Var.w9 = new h3a((Object) this, (byte) 18);
                return zt1Var;
            case 3:
                k08 k08Var = (k08) obj;
                g08 g08Var = k08Var.b[i];
                Context context2 = (Context) obj2;
                g08Var.h = k08Var.I0(context2, i);
                g08Var.i = null;
                f08 f08Var = g08Var.h;
                bqdVar = ((e) k08Var).resourceProvider;
                zz7 zz7Var = new zz7(this, (Context) obj2, f08Var, bqdVar, new jr7(this, i, b3), i);
                g08Var.j = zz7Var;
                go0 go0Var = k08Var.getBaseSimpleGlass().c;
                bqdVar2 = ((e) k08Var).resourceProvider;
                jo0 s = d0g.s(bqdVar2);
                FrameLayout frameLayout = zz7Var.d;
                frameLayout.setElevation(0.0f);
                eo0 c = go0Var.c(frameLayout, null, false);
                c.q(s);
                c.s(an.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                zz7Var.setClipChildren(false);
                zz7Var.setClipToPadding(false);
                k08Var.J0(context2, i);
                g08Var.j.addView(g08Var.k, hyg.e(-2, 60, 49));
                k08Var.k2(i);
                return g08Var.j;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new nw6(this, (byte) 29));
                return frameLayout2;
            case 5:
                return new zr9((as9) obj, (Context) obj2);
            case 6:
                fp3 fp3Var = (fp3) obj;
                yp3 yp3Var = fp3Var.P0;
                if (i == 1) {
                    return fp3Var.d0;
                }
                if (i == 3) {
                    return fp3Var.l0;
                }
                if (i == 4) {
                    return fp3Var.q0;
                }
                if (i == 5) {
                    return fp3Var.x0;
                }
                byte b5 = 21;
                if (i == 2) {
                    zca zcaVar = new zca(fp3Var.N0, yp3Var);
                    fp3Var.M0 = zcaVar;
                    zcaVar.b(fp3Var.Z0, fp3Var.a1, false);
                    fp3Var.M0.b.setClipToPadding(false);
                    fp3Var.M0.b.l(new jea(this, b4));
                    fp3Var.M0.b.J0(new bx9(fp3Var, b5));
                    fp3Var.M0.setUiCallback(fp3Var);
                    return fp3Var.M0;
                }
                if (i == 6) {
                    return fp3Var.v0;
                }
                np4 np4Var2 = new np4(yp3Var);
                np4Var2.setChatPreviewDelegate(fp3Var.V0);
                np4Var2.setUiCallback(fp3Var);
                np4Var2.j(fp3Var.Z0, fp3Var.a1, false);
                go0 go0Var2 = fp3Var.c1;
                if (go0Var2 != null) {
                    np4Var2.setBlurredBackgroundDrawableFactory(go0Var2);
                }
                cw cwVar = np4Var2.b;
                cwVar.setClipToPadding(false);
                cwVar.l(new jea(this, b2));
                cwVar.J0(new bx9(fp3Var, b5));
                return np4Var2;
            case 7:
                hdb hdbVar = (hdb) obj;
                if (i == 0) {
                    hdbVar.s2(false);
                    k85 k85Var = hdbVar.W1;
                    if (k85Var == null) {
                        return null;
                    }
                    rbbVar = k85Var.S1;
                } else if (i == 1) {
                    rbbVar = hdbVar.S1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    hdbVar.s2(true);
                    k85 k85Var2 = hdbVar.X1;
                    if (k85Var2 == null) {
                        return null;
                    }
                    rbbVar = k85Var2.S1;
                }
                an.F2(rbbVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(rbbVar, hyg.e(-1, -1, q28.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new nsa(this, (byte) 27));
                return frameLayout4;
            case 9:
                d2e d2eVar = (d2e) obj;
                h2e h2eVar = d2eVar.z0;
                if (i == 1) {
                    return d2eVar.c0;
                }
                if (i == 2) {
                    i2 = ((e) h2eVar).currentAccount;
                    zca zcaVar2 = new zca(i2, h2eVar);
                    zcaVar2.setUiCallback(d2eVar);
                    np4Var = zcaVar2;
                } else {
                    np4 np4Var3 = new np4(h2eVar);
                    np4Var3.setChatPreviewDelegate(d2eVar.x0);
                    np4Var3.setUiCallback(d2eVar);
                    np4Var = np4Var3;
                }
                return np4Var;
            case 10:
                return new l69((Context) obj2, (byte) 23);
            default:
                bwe bweVar = (bwe) obj;
                qce[] qceVarArr = bweVar.C0;
                qce qceVar = qceVarArr[i];
                if (qceVar != null) {
                    return qceVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) bweVar).currentAccount;
                i4 = ((e) bweVar).classGuid;
                c0 c0Var = new c0(this, i, b3);
                kue kueVar = new kue(bweVar);
                kue kueVar2 = new kue(bweVar);
                bqdVar3 = ((e) bweVar).resourceProvider;
                x94 x94Var = new x94(context3, i3, i4, false, c0Var, kueVar, kueVar2, bqdVar3, i == 1 ? 3 : -1, 1);
                qceVarArr[i] = x94Var;
                bweVar.s1(i);
                da5Var = ((e) bweVar).glassEngine;
                da5Var.b(x94Var);
                x94Var.setFocusableInTouchMode(false);
                x94Var.setClipChildren(false);
                x94Var.setClipToPadding(false);
                if (i == 0) {
                    x94Var.z1();
                } else {
                    x94Var.setSelectorType(9);
                    x94Var.setSelectorDrawableColor(0);
                }
                x94Var.j3.r = false;
                x94Var.l(new k8e(this, i));
                qceVarArr[i] = x94Var;
                return x94Var;
        }
    }

    @Override // ine
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((uxa) obj2).f.size() + 1;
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
                hdb hdbVar = (hdb) obj2;
                return (hdbVar.B1(true) ? 1 : 0) + (hdbVar.B1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((bwe) obj2).o0 ? 2 : 1;
        }
    }

    @Override // ine
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((aob) ((uxa) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // ine
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? oo6.M0(2131746274, null) : o6e.H0(((aob) ((uxa) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? oo6.M0(2131745271, null) : oo6.M0(2131745274, null) : oo6.M0(2131745300, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((kea) arrayList.get(i)).a == 0) {
                    return oo6.M0(2131745385, null);
                }
                if (((kea) arrayList.get(i)).a == 1) {
                    return oo6.M0(2131752182, null);
                }
                if (((kea) arrayList.get(i)).a == 4) {
                    return oo6.M0(2131754131, null);
                }
                if (((kea) arrayList.get(i)).a == 6) {
                    return oo6.M0(2131745295, null);
                }
                if (((kea) arrayList.get(i)).a == 2) {
                    return oo6.M0(2131751266, null);
                }
                if (((kea) arrayList.get(i)).a == 5) {
                    return oo6.M0(2131746148, null);
                }
                dq4 dq4Var = fq4.n3[((kea) arrayList.get(i)).b];
                String str = dq4Var.c;
                return str != null ? str : oo6.M0(dq4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((b2e) arrayList2.get(i)).a == 0) {
                    return oo6.M0(2131745318, null);
                }
                if (((b2e) arrayList2.get(i)).a == 1) {
                    return oo6.M0(2131751266, null);
                }
                dq4 dq4Var2 = fq4.n3[((b2e) arrayList2.get(i)).b];
                String str2 = dq4Var2.c;
                return str2 != null ? str2 : oo6.M0(dq4Var2.b, null);
            case 11:
                return oo6.M0(i == 0 ? 2131742342 : 2131742613, null);
            default:
                return super.g(i);
        }
    }

    @Override // ine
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
                if (((kea) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((kea) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((kea) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((kea) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((kea) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((kea) arrayList.get(i)).a != 6) {
                    return ((kea) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((hdb) this.c).B1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((b2e) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((b2e) arrayList2.get(i)).a != 1) {
                    return ((b2e) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new kea(0));
        fp3 fp3Var = (fp3) this.c;
        if (fp3Var.Y0 == 0) {
            if (fp3Var.w0) {
                arrayList.add(new kea(5));
            }
            arrayList.add(new kea(1));
            arrayList.add(new kea(4));
            arrayList.add(new kea(6));
            if (fp3Var.U0) {
                return;
            }
            kea keaVar = new kea(3);
            keaVar.b = (byte) 0;
            arrayList.add(keaVar);
            qo3 qo3Var = fp3Var.f1.K3;
            if (qo3Var == null || !qo3Var.c()) {
                arrayList.add(new kea(2));
            }
            kea keaVar2 = new kea(3);
            keaVar2.b = (byte) 1;
            arrayList.add(keaVar2);
            kea keaVar3 = new kea(3);
            keaVar3.b = (byte) 2;
            arrayList.add(keaVar3);
            kea keaVar4 = new kea(3);
            keaVar4.b = (byte) 3;
            arrayList.add(keaVar4);
            kea keaVar5 = new kea(3);
            keaVar5.b = (byte) 4;
            arrayList.add(keaVar5);
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public wp0(vq0 vq0Var, yja yjaVar) {
        this.a = (byte) 0;
        this.b = vq0Var;
        this.c = yjaVar;
    }

    public wp0(fp3 fp3Var) {
        this.a = (byte) 6;
        this.c = fp3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ wp0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
