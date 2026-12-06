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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class vhb implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    public /* synthetic */ vhb(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        boolean z;
        e0c e0cVar;
        gib gibVar;
        byte b = this.a;
        int i = 0;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                un4 un4Var = kjbVar.s;
                float floatValue = ((Float) obj).floatValue();
                un4Var.o = floatValue;
                un4Var.n = un4.f(floatValue);
                un4Var.g();
                break;
            case 1:
                un4 un4Var2 = kjbVar.s;
                un4Var2.p = ((Float) obj).floatValue();
                un4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                ufb ufbVar = kjbVar.L1;
                if (ufbVar != null) {
                    ul.y2(ufbVar.g0);
                    kjbVar.L1.g0 = bitmap;
                    ohb ohbVar = kjbVar.r0;
                    if (ohbVar != null) {
                        ohbVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                ufb ufbVar2 = (ufb) obj;
                kjbVar.W(ufbVar2, false);
                int i2 = kjbVar.c;
                vdb O1 = qh7.s1(i2).O1();
                qm6 qm6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                udb udbVar = new udb(O1, ufbVar2);
                boolean z2 = ufbVar2.g;
                long j = udbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) qm6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        qm6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(ufbVar2.f), udbVar);
                } else {
                    O1.c(j, udbVar, O1.b, false);
                }
                O1.c(j, udbVar, O1.c, true);
                if (j != uic.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (ai3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (ai3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = qh7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                udbVar.d();
                yt7.f(i3).k(yt7.A5, new Object[0]);
                if (ufbVar2.c && !ufbVar2.g) {
                    qh7.s1(i2).O1().w.b(ufbVar2);
                }
                if (ufbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(ufbVar2.a).cancelRequest(ufbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                p59 p59Var = (p59) obj;
                if (kjbVar.D0 != null) {
                    kjbVar.E0.setLink(p59Var == null ? null : p59Var.a);
                    yib yibVar = kjbVar.B0;
                    if (yibVar != null) {
                        yibVar.c.b(kjbVar.E0.E ? (p59) kjbVar.D0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                ufb ufbVar3 = kjbVar.L1;
                if (ufbVar3 != null) {
                    ufbVar3.I0 = num.intValue();
                    qh7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                b83 b83Var = kjbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                r21 r21Var = new s21(kjbVar.b, new tz((byte) 15)).a;
                WindowManager.LayoutParams layout = r21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = kjbVar.r.getWidth();
                    layout.y = (int) (kjbVar.r.getY() + ul.M(56.0f));
                    s21 s21Var = r21Var.a;
                    s21Var.getWindow().setAttributes(s21Var.b);
                }
                r21Var.setTouchable(true);
                new h41(r21Var, b83Var).G(R.raw.fire_on, 3, ul.P2(fg6.G(intValue, "StoryPeriodPremium", new Object[0]), svb.Xc, 0, new eib(kjbVar, (byte) 2), b83Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (e0cVar = kjbVar.a1) != null && e0cVar.Q) {
                    e0cVar.Q = false;
                    if (e0cVar.F && e0cVar.h == null) {
                        e0cVar.H = true;
                        yzb yzbVar = e0cVar.a;
                        if (yzbVar != null) {
                            yzbVar.b1(true);
                        }
                    }
                }
                kjbVar.Y0.x(2, bool.booleanValue());
                kjbVar.Z0.clearAnimation();
                er8.s(kjbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                z31 z31Var = z31.x;
                if (z31Var != null && z31Var.a == 2) {
                    z31Var.l();
                    break;
                }
                break;
            case 8:
                kjbVar.j();
                kjbVar.k();
                kjbVar.g((Runnable) obj);
                break;
            case 9:
                vm2 vm2Var = (vm2) obj;
                yib yibVar2 = kjbVar.B0;
                kjbVar.A0 = vm2Var;
                yibVar2.o(vm2Var);
                kjbVar.J0.setSelected(vm2Var);
                pib pibVar = kjbVar.C0;
                if (pibVar != null) {
                    pibVar.recordHevc = !kjbVar.B0.i();
                }
                kjbVar.H0.setDrawable(new wm2(vm2Var, false));
                kjbVar.c0(kjbVar.I0, kjbVar.J0.e, true);
                kjbVar.P0.e(true, kjbVar.B0.i() ? kjbVar.B0.getFilledProgress() : 0.0f);
                px4 px4Var = kjbVar.N0;
                if (px4Var != null) {
                    px4Var.setMultipleOnClick(kjbVar.B0.i());
                    kjbVar.N0.setMaxCount(Math.min(10, vm2.b() - kjbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                kjbVar.P = true;
                kjbVar.p(true);
                ul.f3(new mo0((mkc) obj, (byte) 14), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!kjbVar.Q1 && !kjbVar.R1) {
                    int intValue2 = num2.intValue();
                    kjbVar.P1 = intValue2;
                    kjbVar.p0.a(intValue2 == -1, true);
                    kjbVar.i0(kjbVar.P1 == 1 && !kjbVar.J0.e, true);
                    kjbVar.R0.a(num2.intValue());
                    uc9 uc9Var = kjbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    uc9Var.o0 = -1.0f;
                    uc9Var.p0 = z3;
                    uc9Var.invalidate();
                    if (num2.intValue() == -1) {
                        pib pibVar2 = kjbVar.C0;
                        if (pibVar2 != null && pibVar2.isDual()) {
                            kjbVar.C0.toggleDual();
                        }
                        uk5 uk5Var = kjbVar.m1;
                        if (uk5Var != null) {
                            uk5Var.f(true);
                        }
                        uk5 uk5Var2 = kjbVar.n1;
                        if (uk5Var2 != null) {
                            uk5Var2.f(true);
                        }
                        uk5 uk5Var3 = kjbVar.X0;
                        if (uk5Var3 != null) {
                            uk5Var3.f(true);
                        }
                        kjbVar.B0.o(null);
                        kjbVar.B0.b();
                        kjbVar.J0.setSelected((vm2) null);
                        pib pibVar3 = kjbVar.C0;
                        if (pibVar3 != null) {
                            pibVar3.recordHevc = !kjbVar.B0.i();
                        }
                    }
                    kjbVar.J0.a(false, true);
                    kjbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                uc9 uc9Var2 = kjbVar.P0;
                uc9Var2.o0 = f.floatValue();
                uc9Var2.invalidate();
                kjbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                kjbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                kjbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                kjbVar.Q0.setAlpha(ul.z1(f.floatValue(), 0.0f, -1.0f));
                kjbVar.Q0.setScaleX(ul.T1(0.8f, 1.0f, ul.z1(f.floatValue(), 0.0f, -1.0f)));
                kjbVar.Q0.setScaleY(ul.T1(0.8f, 1.0f, ul.z1(f.floatValue(), 0.0f, -1.0f)));
                kjbVar.Q0.setTranslationY(ul.W1(ul.z1(f.floatValue(), 0.0f, -1.0f), ul.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    kjbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (kjbVar.L1 != null) {
                    ajb ajbVar = kjbVar.d1;
                    if (!ajbVar.O1) {
                        ajbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                kjbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            kjbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        kjbVar.t();
                                        kjbVar.G();
                                        oib oibVar = kjbVar.w1;
                                        if (oibVar != null) {
                                            oibVar.L0(1);
                                            oibVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    kjbVar.l0(0, false, true);
                                    oib oibVar2 = kjbVar.w1;
                                    if (oibVar2 != null) {
                                        oibVar2.L0(2);
                                        oibVar2.P1 = true;
                                        oibVar2.f0(true);
                                        kjbVar.w1.m0 = true;
                                        break;
                                    }
                                }
                            } else {
                                kjbVar.l0(0, false, true);
                                oib oibVar3 = kjbVar.w1;
                                if (oibVar3 != null) {
                                    oibVar3.m0 = false;
                                    oibVar3.L0(0);
                                    oibVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            kjbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = kjbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(kjbVar.h0 == 2 ? ul.M(68.0f) : ul.M(64.0f) + (-(ul.M(12.0f) + kjbVar.d1.getEditTextHeight())));
                }
                gib gibVar2 = kjbVar.e1;
                if (gibVar2 != null) {
                    int i6 = -(ul.M(24.0f) + kjbVar.d1.getEditTextHeight());
                    gibVar2.setTranslationY(i6 - (kjbVar.a1 == null ? 0 : r1.getContentHeight() - ul.M(5.0f)));
                }
                z31 z31Var2 = z31.x;
                if (z31Var2 != null && z31Var2.a == 2) {
                    z31Var2.l();
                }
                if (kjbVar.d1.p0 && (gibVar = kjbVar.e1) != null) {
                    gibVar.d(false, true);
                    break;
                }
                break;
            case 15:
                mhb mhbVar = (mhb) obj;
                ufb ufbVar4 = kjbVar.L1;
                if (ufbVar4 != null) {
                    ufbVar4.E0 = mhbVar;
                }
                ArrayList arrayList3 = kjbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((ufb) obj2).E0 = mhbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ufb ufbVar5 = kjbVar.L1;
                if (ufbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    ufbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = kjbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((ufb) obj3).v0 = kjbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                ufb ufbVar6 = kjbVar.L1;
                if (ufbVar6 != null) {
                    ufbVar6.w0 = hashSet;
                    ArrayList arrayList5 = kjbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((ufb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                ufb ufbVar7 = kjbVar.L1;
                if (ufbVar7 != null) {
                    Bitmap bitmap3 = ufbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    kjbVar.L1.g0 = bitmap2;
                    ohb ohbVar2 = kjbVar.r0;
                    if (ohbVar2 != null) {
                        ohbVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                kjbVar.z0 = (mhb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                l9a l9aVar = kjbVar.p0;
                kjbVar.y0 = inputPeer2;
                l9aVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                l9a l9aVar2 = kjbVar.p0;
                kjbVar.y0 = inputPeer3;
                l9aVar2.set(inputPeer3);
                break;
        }
    }
}
