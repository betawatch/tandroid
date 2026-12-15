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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xjb implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;

    public /* synthetic */ xjb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        boolean z;
        k2c k2cVar;
        jkb jkbVar;
        byte b = this.a;
        int i = 0;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                mo4 mo4Var = nlbVar.s;
                float floatValue = ((Float) obj).floatValue();
                mo4Var.o = floatValue;
                mo4Var.n = mo4.f(floatValue);
                mo4Var.g();
                break;
            case 1:
                mo4 mo4Var2 = nlbVar.s;
                mo4Var2.p = ((Float) obj).floatValue();
                mo4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                whb whbVar = nlbVar.L1;
                if (whbVar != null) {
                    bm.z2(whbVar.g0);
                    nlbVar.L1.g0 = bitmap;
                    rjb rjbVar = nlbVar.r0;
                    if (rjbVar != null) {
                        rjbVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                whb whbVar2 = (whb) obj;
                nlbVar.W(whbVar2, false);
                int i2 = nlbVar.c;
                yfb O1 = ij7.s1(i2).O1();
                ro6 ro6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                xfb xfbVar = new xfb(O1, whbVar2);
                boolean z2 = whbVar2.g;
                long j = xfbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) ro6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        ro6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(whbVar2.f), xfbVar);
                } else {
                    O1.c(j, xfbVar, O1.b, false);
                }
                O1.c(j, xfbVar, O1.c, true);
                if (j != wkc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (ri3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
                            arrayList2.add(0, (TL_stories.PeerStories) arrayList2.remove(i4));
                            z = true;
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < arrayList.size()) {
                                if (ri3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
                                    arrayList.add(0, (TL_stories.PeerStories) arrayList.remove(i5));
                                    z = true;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                        tL_peerStories.peer = ij7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                xfbVar.d();
                ov7.f(i3).k(ov7.A5, new Object[0]);
                if (whbVar2.c && !whbVar2.g) {
                    ij7.s1(i2).O1().w.b(whbVar2);
                }
                if (whbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(whbVar2.a).cancelRequest(whbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                n79 n79Var = (n79) obj;
                if (nlbVar.D0 != null) {
                    nlbVar.E0.setLink(n79Var == null ? null : n79Var.a);
                    blb blbVar = nlbVar.B0;
                    if (blbVar != null) {
                        blbVar.c.b(nlbVar.E0.E ? (n79) nlbVar.D0.d : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                whb whbVar3 = nlbVar.L1;
                if (whbVar3 != null) {
                    whbVar3.I0 = num.intValue();
                    ij7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                s83 s83Var = nlbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(nlbVar.b, new zz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = nlbVar.r.getWidth();
                    layout.y = (int) (nlbVar.r.getY() + bm.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, s83Var).G(R.raw.fire_on, 3, bm.Q2(fi6.G(intValue, "StoryPeriodPremium", new Object[0]), vxb.Rc, 0, new hkb(nlbVar, (byte) 1), s83Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (k2cVar = nlbVar.a1) != null && k2cVar.Q) {
                    k2cVar.Q = false;
                    if (k2cVar.F && k2cVar.h == null) {
                        k2cVar.H = true;
                        e2c e2cVar = k2cVar.a;
                        if (e2cVar != null) {
                            e2cVar.Q(true);
                        }
                    }
                }
                nlbVar.Y0.x(2, bool.booleanValue());
                nlbVar.Z0.clearAnimation();
                zs8.t(nlbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    break;
                }
                break;
            case 8:
                nlbVar.j();
                nlbVar.k();
                nlbVar.g((Runnable) obj);
                break;
            case 9:
                mn2 mn2Var = (mn2) obj;
                blb blbVar2 = nlbVar.B0;
                nlbVar.A0 = mn2Var;
                blbVar2.o(mn2Var);
                nlbVar.J0.setSelected(mn2Var);
                skb skbVar = nlbVar.C0;
                if (skbVar != null) {
                    skbVar.recordHevc = !nlbVar.B0.i();
                }
                nlbVar.H0.setDrawable(new nn2(mn2Var, false));
                nlbVar.c0(nlbVar.I0, nlbVar.J0.e, true);
                nlbVar.P0.e(true, nlbVar.B0.i() ? nlbVar.B0.getFilledProgress() : 0.0f);
                fy4 fy4Var = nlbVar.N0;
                if (fy4Var != null) {
                    fy4Var.setMultipleOnClick(nlbVar.B0.i());
                    nlbVar.N0.setMaxCount(Math.min(10, mn2.b() - nlbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                nlbVar.P = true;
                nlbVar.p(true);
                bm.g3(new so0((qmc) obj, (byte) 13), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!nlbVar.Q1 && !nlbVar.R1) {
                    int intValue2 = num2.intValue();
                    nlbVar.P1 = intValue2;
                    nlbVar.p0.a(intValue2 == -1, true);
                    nlbVar.i0(nlbVar.P1 == 1 && !nlbVar.J0.e, true);
                    nlbVar.R0.a(num2.intValue());
                    se9 se9Var = nlbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    se9Var.o0 = -1.0f;
                    se9Var.p0 = z3;
                    se9Var.invalidate();
                    if (num2.intValue() == -1) {
                        skb skbVar2 = nlbVar.C0;
                        if (skbVar2 != null && skbVar2.isDual()) {
                            nlbVar.C0.toggleDual();
                        }
                        sm5 sm5Var = nlbVar.m1;
                        if (sm5Var != null) {
                            sm5Var.f(true);
                        }
                        sm5 sm5Var2 = nlbVar.n1;
                        if (sm5Var2 != null) {
                            sm5Var2.f(true);
                        }
                        sm5 sm5Var3 = nlbVar.X0;
                        if (sm5Var3 != null) {
                            sm5Var3.f(true);
                        }
                        nlbVar.B0.o(null);
                        nlbVar.B0.b();
                        nlbVar.J0.setSelected((mn2) null);
                        skb skbVar3 = nlbVar.C0;
                        if (skbVar3 != null) {
                            skbVar3.recordHevc = !nlbVar.B0.i();
                        }
                    }
                    nlbVar.J0.a(false, true);
                    nlbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                se9 se9Var2 = nlbVar.P0;
                se9Var2.o0 = f.floatValue();
                se9Var2.invalidate();
                nlbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                nlbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                nlbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                nlbVar.Q0.setAlpha(bm.A1(f.floatValue(), 0.0f, -1.0f));
                nlbVar.Q0.setScaleX(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                nlbVar.Q0.setScaleY(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                nlbVar.Q0.setTranslationY(bm.X1(bm.A1(f.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    nlbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (nlbVar.L1 != null) {
                    dlb dlbVar = nlbVar.d1;
                    if (!dlbVar.O1) {
                        dlbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                nlbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            nlbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        nlbVar.t();
                                        nlbVar.G();
                                        rkb rkbVar = nlbVar.w1;
                                        if (rkbVar != null) {
                                            rkbVar.L0(1);
                                            rkbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    nlbVar.l0(0, false, true);
                                    rkb rkbVar2 = nlbVar.w1;
                                    if (rkbVar2 != null) {
                                        rkbVar2.L0(2);
                                        rkbVar2.Q1 = true;
                                        rkbVar2.f0(true);
                                        nlbVar.w1.n0 = true;
                                        break;
                                    }
                                }
                            } else {
                                nlbVar.l0(0, false, true);
                                rkb rkbVar3 = nlbVar.w1;
                                if (rkbVar3 != null) {
                                    rkbVar3.n0 = false;
                                    rkbVar3.L0(0);
                                    rkbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            nlbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = nlbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(nlbVar.h0 == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + nlbVar.d1.getEditTextHeight())));
                }
                jkb jkbVar2 = nlbVar.e1;
                if (jkbVar2 != null) {
                    int i6 = -(bm.M(24.0f) + nlbVar.d1.getEditTextHeight());
                    jkbVar2.setTranslationY(i6 - (nlbVar.a1 == null ? 0 : r1.getContentHeight() - bm.M(5.0f)));
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (nlbVar.d1.p0 && (jkbVar = nlbVar.e1) != null) {
                    jkbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                pjb pjbVar = (pjb) obj;
                whb whbVar4 = nlbVar.L1;
                if (whbVar4 != null) {
                    whbVar4.E0 = pjbVar;
                }
                ArrayList arrayList3 = nlbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((whb) obj2).E0 = pjbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                whb whbVar5 = nlbVar.L1;
                if (whbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    whbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = nlbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((whb) obj3).v0 = nlbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                whb whbVar6 = nlbVar.L1;
                if (whbVar6 != null) {
                    whbVar6.w0 = hashSet;
                    ArrayList arrayList5 = nlbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((whb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                whb whbVar7 = nlbVar.L1;
                if (whbVar7 != null) {
                    Bitmap bitmap3 = whbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    nlbVar.L1.g0 = bitmap2;
                    rjb rjbVar2 = nlbVar.r0;
                    if (rjbVar2 != null) {
                        rjbVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                nlbVar.z0 = (pjb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                dba dbaVar = nlbVar.p0;
                nlbVar.y0 = inputPeer2;
                dbaVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                dba dbaVar2 = nlbVar.p0;
                nlbVar.y0 = inputPeer3;
                dbaVar2.set(inputPeer3);
                break;
        }
    }
}
