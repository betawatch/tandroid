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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yfb implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nhb b;

    public /* synthetic */ yfb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override // pic
    public final void a(Object obj) {
        boolean z;
        hyb hybVar;
        jgb jgbVar;
        byte b = this.a;
        int i = 0;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                in4 in4Var = nhbVar.s;
                float floatValue = ((Float) obj).floatValue();
                in4Var.o = floatValue;
                in4Var.n = in4.f(floatValue);
                in4Var.g();
                break;
            case 1:
                in4 in4Var2 = nhbVar.s;
                in4Var2.p = ((Float) obj).floatValue();
                in4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                vdb vdbVar = nhbVar.L1;
                if (vdbVar != null) {
                    ol.x2(vdbVar.g0);
                    nhbVar.L1.g0 = bitmap;
                    rfb rfbVar = nhbVar.r0;
                    if (rfbVar != null) {
                        rfbVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                vdb vdbVar2 = (vdb) obj;
                nhbVar.W(vdbVar2, false);
                int i2 = nhbVar.c;
                wbb O1 = yg7.s1(i2).O1();
                zl6 zl6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                vbb vbbVar = new vbb(O1, vdbVar2);
                boolean z2 = vdbVar2.g;
                long j = vbbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) zl6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        zl6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(vdbVar2.f), vbbVar);
                } else {
                    O1.c(j, vbbVar, O1.b, false);
                }
                O1.c(j, vbbVar, O1.c, true);
                if (j != xgc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (uh3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (uh3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = yg7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                vbbVar.d();
                ds7.f(i3).k(ds7.y5, new Object[0]);
                if (vdbVar2.c && !vdbVar2.g) {
                    yg7.s1(i2).O1().w.b(vdbVar2);
                }
                if (vdbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(vdbVar2.a).cancelRequest(vdbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                v39 v39Var = (v39) obj;
                if (nhbVar.D0 != null) {
                    nhbVar.E0.setLink(v39Var == null ? null : v39Var.a);
                    bhb bhbVar = nhbVar.B0;
                    if (bhbVar != null) {
                        bhbVar.c.b(nhbVar.E0.E ? (v39) nhbVar.D0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                vdb vdbVar3 = nhbVar.L1;
                if (vdbVar3 != null) {
                    vdbVar3.I0 = num.intValue();
                    yg7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                w73 w73Var = nhbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                l21 l21Var = new m21(nhbVar.b, new nz((byte) 15)).a;
                WindowManager.LayoutParams layout = l21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = nhbVar.r.getWidth();
                    layout.y = (int) (nhbVar.r.getY() + ol.M(56.0f));
                    m21 m21Var = l21Var.a;
                    m21Var.getWindow().setAttributes(m21Var.b);
                }
                l21Var.setTouchable(true);
                new b41(l21Var, w73Var).G(R.raw.fire_on, 3, ol.O2(of6.G(intValue, "StoryPeriodPremium", new Object[0]), wtb.Xc, 0, new hgb(nhbVar, (byte) 2), w73Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (hybVar = nhbVar.a1) != null && hybVar.Q) {
                    hybVar.Q = false;
                    if (hybVar.F && hybVar.h == null) {
                        hybVar.H = true;
                        ayb aybVar = hybVar.a;
                        if (aybVar != null) {
                            aybVar.e1(true);
                        }
                    }
                }
                nhbVar.Y0.x(2, bool.booleanValue());
                nhbVar.Z0.clearAnimation();
                np8.s(nhbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                t31 t31Var = t31.x;
                if (t31Var != null && t31Var.a == 2) {
                    t31Var.l();
                    break;
                }
                break;
            case 8:
                nhbVar.j();
                nhbVar.k();
                nhbVar.g((Runnable) obj);
                break;
            case 9:
                rm2 rm2Var = (rm2) obj;
                bhb bhbVar2 = nhbVar.B0;
                nhbVar.A0 = rm2Var;
                bhbVar2.o(rm2Var);
                nhbVar.J0.setSelected(rm2Var);
                sgb sgbVar = nhbVar.C0;
                if (sgbVar != null) {
                    sgbVar.recordHevc = !nhbVar.B0.i();
                }
                nhbVar.H0.setDrawable(new sm2(rm2Var, false));
                nhbVar.c0(nhbVar.I0, nhbVar.J0.e, true);
                nhbVar.P0.e(true, nhbVar.B0.i() ? nhbVar.B0.getFilledProgress() : 0.0f);
                zw4 zw4Var = nhbVar.N0;
                if (zw4Var != null) {
                    zw4Var.setMultipleOnClick(nhbVar.B0.i());
                    nhbVar.N0.setMaxCount(Math.min(10, rm2.b() - nhbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                nhbVar.P = true;
                nhbVar.p(true);
                ol.e3(new go0((pic) obj, (byte) 14), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!nhbVar.Q1 && !nhbVar.R1) {
                    int intValue2 = num2.intValue();
                    nhbVar.P1 = intValue2;
                    nhbVar.p0.a(intValue2 == -1, true);
                    nhbVar.i0(nhbVar.P1 == 1 && !nhbVar.J0.e, true);
                    nhbVar.R0.a(num2.intValue());
                    db9 db9Var = nhbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    db9Var.o0 = -1.0f;
                    db9Var.p0 = z3;
                    db9Var.invalidate();
                    if (num2.intValue() == -1) {
                        sgb sgbVar2 = nhbVar.C0;
                        if (sgbVar2 != null && sgbVar2.isDual()) {
                            nhbVar.C0.toggleDual();
                        }
                        ek5 ek5Var = nhbVar.m1;
                        if (ek5Var != null) {
                            ek5Var.f(true);
                        }
                        ek5 ek5Var2 = nhbVar.n1;
                        if (ek5Var2 != null) {
                            ek5Var2.f(true);
                        }
                        ek5 ek5Var3 = nhbVar.X0;
                        if (ek5Var3 != null) {
                            ek5Var3.f(true);
                        }
                        nhbVar.B0.o(null);
                        nhbVar.B0.b();
                        nhbVar.J0.setSelected((rm2) null);
                        sgb sgbVar3 = nhbVar.C0;
                        if (sgbVar3 != null) {
                            sgbVar3.recordHevc = !nhbVar.B0.i();
                        }
                    }
                    nhbVar.J0.a(false, true);
                    nhbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                db9 db9Var2 = nhbVar.P0;
                db9Var2.o0 = f.floatValue();
                db9Var2.invalidate();
                nhbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                nhbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                nhbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                nhbVar.Q0.setAlpha(ol.y1(f.floatValue(), 0.0f, -1.0f));
                nhbVar.Q0.setScaleX(ol.S1(0.8f, 1.0f, ol.y1(f.floatValue(), 0.0f, -1.0f)));
                nhbVar.Q0.setScaleY(ol.S1(0.8f, 1.0f, ol.y1(f.floatValue(), 0.0f, -1.0f)));
                nhbVar.Q0.setTranslationY(ol.V1(ol.y1(f.floatValue(), 0.0f, -1.0f), ol.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    nhbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (nhbVar.L1 != null) {
                    dhb dhbVar = nhbVar.d1;
                    if (!dhbVar.O1) {
                        dhbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                nhbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            nhbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        nhbVar.t();
                                        nhbVar.G();
                                        rgb rgbVar = nhbVar.w1;
                                        if (rgbVar != null) {
                                            rgbVar.S0(1);
                                            rgbVar.B0();
                                            break;
                                        }
                                    }
                                } else {
                                    nhbVar.l0(0, false, true);
                                    rgb rgbVar2 = nhbVar.w1;
                                    if (rgbVar2 != null) {
                                        rgbVar2.S0(2);
                                        rgbVar2.j2 = true;
                                        rgbVar2.n0(true);
                                        nhbVar.w1.G0 = true;
                                        break;
                                    }
                                }
                            } else {
                                nhbVar.l0(0, false, true);
                                rgb rgbVar3 = nhbVar.w1;
                                if (rgbVar3 != null) {
                                    rgbVar3.G0 = false;
                                    rgbVar3.S0(0);
                                    rgbVar3.E0(null, true);
                                    break;
                                }
                            }
                        } else {
                            nhbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = nhbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(nhbVar.h0 == 2 ? ol.M(68.0f) : ol.M(64.0f) + (-(ol.M(12.0f) + nhbVar.d1.getEditTextHeight())));
                }
                jgb jgbVar2 = nhbVar.e1;
                if (jgbVar2 != null) {
                    int i6 = -(ol.M(24.0f) + nhbVar.d1.getEditTextHeight());
                    jgbVar2.setTranslationY(i6 - (nhbVar.a1 == null ? 0 : r1.getContentHeight() - ol.M(5.0f)));
                }
                t31 t31Var2 = t31.x;
                if (t31Var2 != null && t31Var2.a == 2) {
                    t31Var2.l();
                }
                if (nhbVar.d1.p0 && (jgbVar = nhbVar.e1) != null) {
                    jgbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                pfb pfbVar = (pfb) obj;
                vdb vdbVar4 = nhbVar.L1;
                if (vdbVar4 != null) {
                    vdbVar4.E0 = pfbVar;
                }
                ArrayList arrayList3 = nhbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((vdb) obj2).E0 = pfbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                vdb vdbVar5 = nhbVar.L1;
                if (vdbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    vdbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = nhbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((vdb) obj3).v0 = nhbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                vdb vdbVar6 = nhbVar.L1;
                if (vdbVar6 != null) {
                    vdbVar6.w0 = hashSet;
                    ArrayList arrayList5 = nhbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((vdb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                vdb vdbVar7 = nhbVar.L1;
                if (vdbVar7 != null) {
                    Bitmap bitmap3 = vdbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    nhbVar.L1.g0 = bitmap2;
                    rfb rfbVar2 = nhbVar.r0;
                    if (rfbVar2 != null) {
                        rfbVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                nhbVar.z0 = (pfb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                s7a s7aVar = nhbVar.p0;
                nhbVar.y0 = inputPeer2;
                s7aVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                s7a s7aVar2 = nhbVar.p0;
                nhbVar.y0 = inputPeer3;
                s7aVar2.set(inputPeer3);
                break;
        }
    }
}
