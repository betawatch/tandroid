// default package

import android.graphics.Bitmap;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ycb implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;

    public /* synthetic */ ycb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        boolean z;
        oze ozeVar;
        kdb kdbVar;
        byte b = this.a;
        int i = 0;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                xm4 xm4Var = nebVar.s;
                float floatValue = ((Float) obj).floatValue();
                xm4Var.o = floatValue;
                xm4Var.n = xm4.f(floatValue);
                xm4Var.g();
                break;
            case 1:
                xm4 xm4Var2 = nebVar.s;
                xm4Var2.p = ((Float) obj).floatValue();
                xm4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                bbb bbbVar = nebVar.O1;
                if (bbbVar != null) {
                    pm.A2(bbbVar.g0);
                    nebVar.O1.g0 = bitmap;
                    tcb tcbVar = nebVar.u0;
                    if (tcbVar != null) {
                        tcbVar.K0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                bbb bbbVar2 = (bbb) obj;
                nebVar.W(bbbVar2, false);
                int i2 = nebVar.c;
                t8b S1 = gg7.w1(i2).S1();
                bm6 bm6Var = S1.e;
                int i3 = S1.a;
                ArrayList arrayList = S1.h;
                ArrayList arrayList2 = S1.g;
                s8b s8bVar = new s8b(S1, bbbVar2);
                boolean z2 = bbbVar2.g;
                long j = s8bVar.N;
                if (z2) {
                    HashMap hashMap = (HashMap) bm6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        bm6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(bbbVar2.f), s8bVar);
                } else {
                    S1.c(j, s8bVar, S1.b, false);
                }
                S1.c(j, s8bVar, S1.c, true);
                if (j != zhf.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (nth.n(((qnc) arrayList2.get(i4)).peer) == j) {
                            arrayList2.add(0, (qnc) arrayList2.remove(i4));
                            z = true;
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < arrayList.size()) {
                                if (nth.n(((qnc) arrayList.get(i5)).peer) == j) {
                                    arrayList.add(0, (qnc) arrayList.remove(i5));
                                    z = true;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        rnc rncVar = new rnc();
                        rncVar.peer = gg7.w1(i3).C1(j);
                        S1.d0(j, rncVar);
                        arrayList2.add(0, rncVar);
                        S1.Q(j);
                    }
                }
                s8bVar.d();
                ws7.f(i3).k(ws7.E5, new Object[0]);
                if (bbbVar2.c && !bbbVar2.g) {
                    gg7.w1(i2).S1().w.b(bbbVar2);
                }
                if (bbbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(bbbVar2.a).cancelRequest(bbbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                l39 l39Var = (l39) obj;
                if (nebVar.G0 != null) {
                    nebVar.H0.setLink(l39Var == null ? null : l39Var.a);
                    ceb cebVar = nebVar.E0;
                    if (cebVar != null) {
                        cebVar.c.b(nebVar.H0.H ? (l39) nebVar.G0.d : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                bbb bbbVar3 = nebVar.O1;
                if (bbbVar3 != null) {
                    bbbVar3.I0 = num.intValue();
                    gg7.g1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                j63 j63Var = nebVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                v21 v21Var = new w21(nebVar.b, new k00((byte) 15)).a;
                WindowManager.LayoutParams layout = v21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = nebVar.r.getWidth();
                    layout.y = (int) (nebVar.r.getY() + pm.M(56.0f));
                    w21 w21Var = v21Var.a;
                    w21Var.getWindow().setAttributes(w21Var.b);
                }
                v21Var.setTouchable(true);
                new j41(v21Var, j63Var).G(R.raw.fire_on, 3, pm.S2(rf6.G(intValue, "StoryPeriodPremium", new Object[0]), ave.Rc, 0, new idb(nebVar, (byte) 1), j63Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (ozeVar = nebVar.d1) != null && ozeVar.T) {
                    ozeVar.T = false;
                    if (ozeVar.I && ozeVar.h == null) {
                        ozeVar.K = true;
                        hze hzeVar = ozeVar.a;
                        if (hzeVar != null) {
                            hzeVar.U(true);
                        }
                    }
                }
                nebVar.b1.x(2, bool.booleanValue());
                nebVar.c1.clearAnimation();
                qp8.t(nebVar.c1.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                c41 c41Var = c41.x;
                if (c41Var != null && c41Var.a == 2) {
                    c41Var.l();
                    break;
                }
                break;
            case 8:
                nebVar.j();
                nebVar.k();
                nebVar.g((Runnable) obj);
                break;
            case 9:
                il2 il2Var = (il2) obj;
                ceb cebVar2 = nebVar.E0;
                nebVar.D0 = il2Var;
                cebVar2.o(il2Var);
                nebVar.M0.setSelected(il2Var);
                tdb tdbVar = nebVar.F0;
                if (tdbVar != null) {
                    tdbVar.recordHevc = !nebVar.E0.i();
                }
                nebVar.K0.setDrawable(new jl2(il2Var, false));
                nebVar.c0(nebVar.L0, nebVar.M0.e, true);
                nebVar.S0.e(true, nebVar.E0.i() ? nebVar.E0.getFilledProgress() : 0.0f);
                uw4 uw4Var = nebVar.Q0;
                if (uw4Var != null) {
                    uw4Var.setMultipleOnClick(nebVar.E0.i());
                    nebVar.Q0.setMaxCount(Math.min(10, il2.b() - nebVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                nebVar.S = true;
                nebVar.p(true);
                pm.i3(new ap0((yjf) obj, (byte) 14), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!nebVar.T1 && !nebVar.U1) {
                    int intValue2 = num2.intValue();
                    nebVar.S1 = intValue2;
                    nebVar.s0.a(intValue2 == -1, true);
                    nebVar.i0(nebVar.S1 == 1 && !nebVar.M0.e, true);
                    nebVar.U0.a(num2.intValue());
                    ka9 ka9Var = nebVar.S0;
                    boolean z3 = num2.intValue() == 1;
                    ka9Var.r0 = -1.0f;
                    ka9Var.s0 = z3;
                    ka9Var.invalidate();
                    if (num2.intValue() == -1) {
                        tdb tdbVar2 = nebVar.F0;
                        if (tdbVar2 != null && tdbVar2.isDual()) {
                            nebVar.F0.toggleDual();
                        }
                        wj5 wj5Var = nebVar.p1;
                        if (wj5Var != null) {
                            wj5Var.f(true);
                        }
                        wj5 wj5Var2 = nebVar.q1;
                        if (wj5Var2 != null) {
                            wj5Var2.f(true);
                        }
                        wj5 wj5Var3 = nebVar.a1;
                        if (wj5Var3 != null) {
                            wj5Var3.f(true);
                        }
                        nebVar.E0.o(null);
                        nebVar.E0.b();
                        nebVar.M0.setSelected((il2) null);
                        tdb tdbVar3 = nebVar.F0;
                        if (tdbVar3 != null) {
                            tdbVar3.recordHevc = !nebVar.E0.i();
                        }
                    }
                    nebVar.M0.a(false, true);
                    nebVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                ka9 ka9Var2 = nebVar.S0;
                ka9Var2.r0 = f.floatValue();
                ka9Var2.invalidate();
                nebVar.S0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                nebVar.S0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                nebVar.T0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                nebVar.T0.setAlpha(pm.B1(f.floatValue(), 0.0f, -1.0f));
                nebVar.T0.setScaleX(pm.V1(0.8f, 1.0f, pm.B1(f.floatValue(), 0.0f, -1.0f)));
                nebVar.T0.setScaleY(pm.V1(0.8f, 1.0f, pm.B1(f.floatValue(), 0.0f, -1.0f)));
                nebVar.T0.setTranslationY(pm.Y1(pm.B1(f.floatValue(), 0.0f, -1.0f), pm.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    nebVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (nebVar.O1 != null) {
                    eeb eebVar = nebVar.g1;
                    if (!eebVar.R1) {
                        eebVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                nebVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            nebVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        nebVar.t();
                                        nebVar.G();
                                        sdb sdbVar = nebVar.z1;
                                        if (sdbVar != null) {
                                            sdbVar.L0(1);
                                            sdbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    nebVar.l0(0, false, true);
                                    sdb sdbVar2 = nebVar.z1;
                                    if (sdbVar2 != null) {
                                        sdbVar2.L0(2);
                                        sdbVar2.V1 = true;
                                        sdbVar2.f0(true);
                                        nebVar.z1.q0 = true;
                                        break;
                                    }
                                }
                            } else {
                                nebVar.l0(0, false, true);
                                sdb sdbVar3 = nebVar.z1;
                                if (sdbVar3 != null) {
                                    sdbVar3.q0 = false;
                                    sdbVar3.L0(0);
                                    sdbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            nebVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = nebVar.c1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(nebVar.k0 == 2 ? pm.M(68.0f) : pm.M(64.0f) + (-(pm.M(12.0f) + nebVar.g1.getEditTextHeight())));
                }
                kdb kdbVar2 = nebVar.h1;
                if (kdbVar2 != null) {
                    int i6 = -(pm.M(24.0f) + nebVar.g1.getEditTextHeight());
                    kdbVar2.setTranslationY(i6 - (nebVar.d1 == null ? 0 : r1.getContentHeight() - pm.M(5.0f)));
                }
                c41 c41Var2 = c41.x;
                if (c41Var2 != null && c41Var2.a == 2) {
                    c41Var2.l();
                }
                if (nebVar.g1.s0 && (kdbVar = nebVar.h1) != null) {
                    kdbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                rcb rcbVar = (rcb) obj;
                bbb bbbVar4 = nebVar.O1;
                if (bbbVar4 != null) {
                    bbbVar4.E0 = rcbVar;
                }
                ArrayList arrayList3 = nebVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((bbb) obj2).E0 = rcbVar;
                    }
                    break;
                }
                break;
            case 16:
                h4c h4cVar = (h4c) obj;
                bbb bbbVar5 = nebVar.O1;
                if (bbbVar5 != null) {
                    if (h4cVar == null) {
                        h4cVar = new q4c();
                    }
                    bbbVar5.v0 = h4cVar;
                    ArrayList arrayList4 = nebVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((bbb) obj3).v0 = nebVar.O1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                bbb bbbVar6 = nebVar.O1;
                if (bbbVar6 != null) {
                    bbbVar6.w0 = hashSet;
                    ArrayList arrayList5 = nebVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((bbb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                bbb bbbVar7 = nebVar.O1;
                if (bbbVar7 != null) {
                    Bitmap bitmap3 = bbbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    nebVar.O1.g0 = bitmap2;
                    tcb tcbVar2 = nebVar.u0;
                    if (tcbVar2 != null) {
                        tcbVar2.K0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                nebVar.C0 = (rcb) obj;
                break;
            case 20:
                h4c h4cVar2 = (h4c) obj;
                e6a e6aVar = nebVar.s0;
                nebVar.B0 = h4cVar2;
                e6aVar.set(h4cVar2);
                break;
            default:
                h4c h4cVar3 = (h4c) obj;
                e6a e6aVar2 = nebVar.s0;
                nebVar.B0 = h4cVar3;
                e6aVar2.set(h4cVar3);
                break;
        }
    }
}
