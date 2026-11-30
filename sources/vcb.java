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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vcb implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    public /* synthetic */ vcb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        boolean z;
        avb avbVar;
        fdb fdbVar;
        byte b = this.a;
        byte b2 = 14;
        int i = 0;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                rab rabVar = jebVar.L1;
                if (rabVar != null) {
                    gl.x2(rabVar.g0);
                    jebVar.L1.g0 = bitmap;
                    ocb ocbVar = jebVar.r0;
                    if (ocbVar != null) {
                        ocbVar.P0(bitmap);
                        break;
                    }
                }
                break;
            case 1:
                rab rabVar2 = (rab) obj;
                jebVar.W(rabVar2, false);
                int i2 = jebVar.c;
                s8b O1 = ce7.s1(i2).O1();
                ej6 ej6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                r8b r8bVar = new r8b(O1, rabVar2);
                boolean z2 = rabVar2.g;
                long j = r8bVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) ej6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        ej6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(rabVar2.f), r8bVar);
                } else {
                    O1.c(j, r8bVar, O1.b, false);
                }
                O1.c(j, r8bVar, O1.c, true);
                if (j != pdc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (fg3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (fg3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = ce7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                r8bVar.d();
                ep7.f(i3).k(ep7.y5, new Object[0]);
                if (rabVar2.c && !rabVar2.g) {
                    ce7.s1(i2).O1().w.b(rabVar2);
                }
                if (rabVar2.e1 != 0) {
                    ConnectionsManager.getInstance(rabVar2.a).cancelRequest(rabVar2.e1, true);
                    break;
                }
                break;
            case 2:
                t09 t09Var = (t09) obj;
                if (jebVar.D0 != null) {
                    jebVar.E0.setLink(t09Var == null ? null : t09Var.a);
                    xdb xdbVar = jebVar.B0;
                    if (xdbVar != null) {
                        xdbVar.c.b(jebVar.E0.E ? (t09) jebVar.D0.d : null);
                        break;
                    }
                }
                break;
            case 3:
                Integer num = (Integer) obj;
                rab rabVar3 = jebVar.L1;
                if (rabVar3 != null) {
                    rabVar3.I0 = num.intValue();
                    ce7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 4:
                g63 g63Var = jebVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                o11 o11Var = new p11(jebVar.b, new oy(b2)).a;
                WindowManager.LayoutParams layout = o11Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = jebVar.r.getWidth();
                    layout.y = (int) (jebVar.r.getY() + gl.M(56.0f));
                    p11 p11Var = o11Var.a;
                    p11Var.getWindow().setAttributes(p11Var.b);
                }
                o11Var.setTouchable(true);
                new e31(o11Var, g63Var).G(R.raw.fire_on, 3, gl.O2(sc6.G(intValue, "StoryPeriodPremium", new Object[0]), pqb.Xc, 0, new tcb(jebVar, (byte) 26), g63Var)).k(true);
                break;
            case 5:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (avbVar = jebVar.a1) != null && avbVar.Q) {
                    avbVar.Q = false;
                    if (avbVar.F && avbVar.h == null) {
                        avbVar.H = true;
                        uub uubVar = avbVar.a;
                        if (uubVar != null) {
                            uubVar.e1(true);
                        }
                    }
                }
                jebVar.Y0.x(2, bool.booleanValue());
                jebVar.Z0.clearAnimation();
                km8.s(jebVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                w21 w21Var = w21.x;
                if (w21Var != null && w21Var.a == 2) {
                    w21Var.l();
                    break;
                }
                break;
            case 6:
                jebVar.j();
                jebVar.k();
                jebVar.g((Runnable) obj);
                break;
            case 7:
                jl2 jl2Var = (jl2) obj;
                xdb xdbVar2 = jebVar.B0;
                jebVar.A0 = jl2Var;
                xdbVar2.o(jl2Var);
                jebVar.J0.setSelected(jl2Var);
                odb odbVar = jebVar.C0;
                if (odbVar != null) {
                    odbVar.recordHevc = !jebVar.B0.i();
                }
                jebVar.H0.setDrawable(new kl2(jl2Var, false));
                jebVar.c0(jebVar.I0, jebVar.J0.e, true);
                jebVar.P0.e(true, jebVar.B0.i() ? jebVar.B0.getFilledProgress() : 0.0f);
                wu4 wu4Var = jebVar.N0;
                if (wu4Var != null) {
                    wu4Var.setMultipleOnClick(jebVar.B0.i());
                    jebVar.N0.setMaxCount(Math.min(10, jl2.b() - jebVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 8:
                jebVar.P = true;
                jebVar.p(true);
                gl.e3(new jn0((gfc) obj, b2), 210L);
                break;
            case 9:
                Integer num2 = (Integer) obj;
                if (!jebVar.Q1 && !jebVar.R1) {
                    int intValue2 = num2.intValue();
                    jebVar.P1 = intValue2;
                    jebVar.p0.a(intValue2 == -1, true);
                    jebVar.i0(jebVar.P1 == 1 && !jebVar.J0.e, true);
                    jebVar.R0.a(num2.intValue());
                    c89 c89Var = jebVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    c89Var.o0 = -1.0f;
                    c89Var.p0 = z3;
                    c89Var.invalidate();
                    if (num2.intValue() == -1) {
                        odb odbVar2 = jebVar.C0;
                        if (odbVar2 != null && odbVar2.isDual()) {
                            jebVar.C0.toggleDual();
                        }
                        jh5 jh5Var = jebVar.m1;
                        if (jh5Var != null) {
                            jh5Var.f(true);
                        }
                        jh5 jh5Var2 = jebVar.n1;
                        if (jh5Var2 != null) {
                            jh5Var2.f(true);
                        }
                        jh5 jh5Var3 = jebVar.X0;
                        if (jh5Var3 != null) {
                            jh5Var3.f(true);
                        }
                        jebVar.B0.o(null);
                        jebVar.B0.b();
                        jebVar.J0.setSelected((jl2) null);
                        odb odbVar3 = jebVar.C0;
                        if (odbVar3 != null) {
                            odbVar3.recordHevc = !jebVar.B0.i();
                        }
                    }
                    jebVar.J0.a(false, true);
                    jebVar.m0(true);
                    break;
                }
                break;
            case 10:
                Float f = (Float) obj;
                c89 c89Var2 = jebVar.P0;
                c89Var2.o0 = f.floatValue();
                c89Var2.invalidate();
                jebVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                jebVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                jebVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                jebVar.Q0.setAlpha(gl.y1(f.floatValue(), 0.0f, -1.0f));
                jebVar.Q0.setScaleX(gl.S1(0.8f, 1.0f, gl.y1(f.floatValue(), 0.0f, -1.0f)));
                jebVar.Q0.setScaleY(gl.S1(0.8f, 1.0f, gl.y1(f.floatValue(), 0.0f, -1.0f)));
                jebVar.Q0.setTranslationY(gl.V1(gl.y1(f.floatValue(), 0.0f, -1.0f), gl.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    jebVar.d(false);
                    break;
                }
                break;
            case 11:
                Integer num3 = (Integer) obj;
                if (jebVar.L1 != null) {
                    zdb zdbVar = jebVar.d1;
                    if (!zdbVar.O1) {
                        zdbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                jebVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            jebVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        jebVar.t();
                                        jebVar.G();
                                        ndb ndbVar = jebVar.w1;
                                        if (ndbVar != null) {
                                            ndbVar.Q0(1);
                                            ndbVar.z0();
                                            break;
                                        }
                                    }
                                } else {
                                    jebVar.l0(0, false, true);
                                    ndb ndbVar2 = jebVar.w1;
                                    if (ndbVar2 != null) {
                                        ndbVar2.Q0(2);
                                        ndbVar2.Z1 = true;
                                        ndbVar2.l0(true);
                                        jebVar.w1.w0 = true;
                                        break;
                                    }
                                }
                            } else {
                                jebVar.l0(0, false, true);
                                ndb ndbVar3 = jebVar.w1;
                                if (ndbVar3 != null) {
                                    ndbVar3.w0 = false;
                                    ndbVar3.Q0(0);
                                    ndbVar3.C0(null, true);
                                    break;
                                }
                            }
                        } else {
                            jebVar.X();
                            break;
                        }
                    }
                }
                break;
            case 12:
                FrameLayout frameLayout = jebVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(jebVar.h0 == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + jebVar.d1.getEditTextHeight())));
                }
                fdb fdbVar2 = jebVar.e1;
                if (fdbVar2 != null) {
                    int i6 = -(gl.M(24.0f) + jebVar.d1.getEditTextHeight());
                    fdbVar2.setTranslationY(i6 - (jebVar.a1 == null ? 0 : r1.getContentHeight() - gl.M(5.0f)));
                }
                w21 w21Var2 = w21.x;
                if (w21Var2 != null && w21Var2.a == 2) {
                    w21Var2.l();
                }
                if (jebVar.d1.p0 && (fdbVar = jebVar.e1) != null) {
                    fdbVar.d(false, true);
                    break;
                }
                break;
            case 13:
                mcb mcbVar = (mcb) obj;
                rab rabVar4 = jebVar.L1;
                if (rabVar4 != null) {
                    rabVar4.E0 = mcbVar;
                }
                ArrayList arrayList3 = jebVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((rab) obj2).E0 = mcbVar;
                    }
                    break;
                }
                break;
            case 14:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                rab rabVar5 = jebVar.L1;
                if (rabVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    rabVar5.v0 = inputPeer;
                    ArrayList arrayList4 = jebVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((rab) obj3).v0 = jebVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 15:
                HashSet hashSet = (HashSet) obj;
                rab rabVar6 = jebVar.L1;
                if (rabVar6 != null) {
                    rabVar6.w0 = hashSet;
                    ArrayList arrayList5 = jebVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((rab) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 16:
                Bitmap bitmap2 = (Bitmap) obj;
                rab rabVar7 = jebVar.L1;
                if (rabVar7 != null) {
                    Bitmap bitmap3 = rabVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    jebVar.L1.g0 = bitmap2;
                    ocb ocbVar2 = jebVar.r0;
                    if (ocbVar2 != null) {
                        ocbVar2.P0(bitmap2);
                        break;
                    }
                }
                break;
            case 17:
                jebVar.z0 = (mcb) obj;
                break;
            case 18:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                t4a t4aVar = jebVar.p0;
                jebVar.y0 = inputPeer2;
                t4aVar.set(inputPeer2);
                break;
            case 19:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                t4a t4aVar2 = jebVar.p0;
                jebVar.y0 = inputPeer3;
                t4aVar2.set(inputPeer3);
                break;
            case 20:
                nl4 nl4Var = jebVar.s;
                float floatValue = ((Float) obj).floatValue();
                nl4Var.o = floatValue;
                nl4Var.n = nl4.f(floatValue);
                nl4Var.g();
                break;
            default:
                nl4 nl4Var2 = jebVar.s;
                nl4Var2.p = ((Float) obj).floatValue();
                nl4Var2.i();
                break;
        }
    }
}
