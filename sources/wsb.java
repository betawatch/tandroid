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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wsb implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ wsb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // ege
    public final void a(Object obj) {
        boolean z;
        bvd bvdVar;
        itb itbVar;
        byte b = this.a;
        byte b2 = 14;
        int i = 0;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                ft4 ft4Var = nubVar.s;
                float floatValue = ((Float) obj).floatValue();
                ft4Var.o = floatValue;
                ft4Var.n = ft4.f(floatValue);
                ft4Var.g();
                break;
            case 1:
                ft4 ft4Var2 = nubVar.s;
                ft4Var2.p = ((Float) obj).floatValue();
                ft4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                vqb vqbVar = nubVar.O1;
                if (vqbVar != null) {
                    an.A2(vqbVar.g0);
                    nubVar.O1.g0 = bitmap;
                    qsb qsbVar = nubVar.u0;
                    if (qsbVar != null) {
                        qsbVar.K0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                vqb vqbVar2 = (vqb) obj;
                nubVar.W(vqbVar2, false);
                int i2 = nubVar.c;
                nob S1 = wp7.w1(i2).S1();
                dv6 dv6Var = S1.e;
                int i3 = S1.a;
                ArrayList arrayList = S1.h;
                ArrayList arrayList2 = S1.g;
                mob mobVar = new mob(S1, vqbVar2);
                boolean z2 = vqbVar2.g;
                long j = mobVar.N;
                if (z2) {
                    HashMap hashMap = (HashMap) dv6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        dv6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(vqbVar2.f), mobVar);
                } else {
                    S1.c(j, mobVar, S1.b, false);
                }
                S1.c(j, mobVar, S1.c, true);
                if (j != aee.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (cm3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (cm3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = wp7.w1(i3).C1(j);
                        S1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        S1.Q(j);
                    }
                }
                mobVar.d();
                q28.f(i3).k(q28.E5, new Object[0]);
                if (vqbVar2.c && !vqbVar2.g) {
                    wp7.w1(i2).S1().w.b(vqbVar2);
                }
                if (vqbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(vqbVar2.a).cancelRequest(vqbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                bf9 bf9Var = (bf9) obj;
                if (nubVar.G0 != null) {
                    nubVar.H0.setLink(bf9Var == null ? null : bf9Var.a);
                    bub bubVar = nubVar.E0;
                    if (bubVar != null) {
                        bubVar.c.b(nubVar.H0.H ? (bf9) nubVar.G0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                vqb vqbVar3 = nubVar.O1;
                if (vqbVar3 != null) {
                    vqbVar3.I0 = num.intValue();
                    wp7.g1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                ta3 ta3Var = nubVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                h41 h41Var = new i41(nubVar.b, new d10(b2)).a;
                WindowManager.LayoutParams layout = h41Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = nubVar.r.getWidth();
                    layout.y = (int) (nubVar.r.getY() + an.M(56.0f));
                    i41 i41Var = h41Var.a;
                    i41Var.getWindow().setAttributes(i41Var.b);
                }
                h41Var.setTouchable(true);
                new w51(h41Var, ta3Var).G(R.raw.fire_on, 3, an.S2(oo6.G(intValue, "StoryPeriodPremium", new Object[0]), fqd.Rc, 0, new gtb(nubVar, (byte) 1), ta3Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (bvdVar = nubVar.d1) != null && bvdVar.T) {
                    bvdVar.T = false;
                    if (bvdVar.I && bvdVar.h == null) {
                        bvdVar.K = true;
                        uud uudVar = bvdVar.a;
                        if (uudVar != null) {
                            uudVar.d1(true);
                        }
                    }
                }
                nubVar.b1.x(2, bool.booleanValue());
                nubVar.c1.clearAnimation();
                g09.t(nubVar.c1.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                p51 p51Var = p51.x;
                if (p51Var != null && p51Var.a == 2) {
                    p51Var.l();
                    break;
                }
                break;
            case 8:
                nubVar.j();
                nubVar.k();
                nubVar.g((Runnable) obj);
                break;
            case 9:
                ip2 ip2Var = (ip2) obj;
                bub bubVar2 = nubVar.E0;
                nubVar.D0 = ip2Var;
                bubVar2.o(ip2Var);
                nubVar.M0.setSelected(ip2Var);
                stb stbVar = nubVar.F0;
                if (stbVar != null) {
                    stbVar.recordHevc = !nubVar.E0.i();
                }
                nubVar.K0.setDrawable(new jp2(ip2Var, false));
                nubVar.c0(nubVar.L0, nubVar.M0.e, true);
                nubVar.S0.e(true, nubVar.E0.i() ? nubVar.E0.getFilledProgress() : 0.0f);
                j35 j35Var = nubVar.Q0;
                if (j35Var != null) {
                    j35Var.setMultipleOnClick(nubVar.E0.i());
                    nubVar.Q0.setMaxCount(Math.min(10, ip2.b() - nubVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                nubVar.S = true;
                nubVar.p(true);
                an.i3(new eq0((ege) obj, b2), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!nubVar.T1 && !nubVar.U1) {
                    int intValue2 = num2.intValue();
                    nubVar.S1 = intValue2;
                    nubVar.s0.a(intValue2 == -1, true);
                    nubVar.i0(nubVar.S1 == 1 && !nubVar.M0.e, true);
                    nubVar.U0.a(num2.intValue());
                    im9 im9Var = nubVar.S0;
                    boolean z3 = num2.intValue() == 1;
                    im9Var.r0 = -1.0f;
                    im9Var.s0 = z3;
                    im9Var.invalidate();
                    if (num2.intValue() == -1) {
                        stb stbVar2 = nubVar.F0;
                        if (stbVar2 != null && stbVar2.isDual()) {
                            nubVar.F0.toggleDual();
                        }
                        ls5 ls5Var = nubVar.p1;
                        if (ls5Var != null) {
                            ls5Var.f(true);
                        }
                        ls5 ls5Var2 = nubVar.q1;
                        if (ls5Var2 != null) {
                            ls5Var2.f(true);
                        }
                        ls5 ls5Var3 = nubVar.a1;
                        if (ls5Var3 != null) {
                            ls5Var3.f(true);
                        }
                        nubVar.E0.o(null);
                        nubVar.E0.b();
                        nubVar.M0.setSelected((ip2) null);
                        stb stbVar3 = nubVar.F0;
                        if (stbVar3 != null) {
                            stbVar3.recordHevc = !nubVar.E0.i();
                        }
                    }
                    nubVar.M0.a(false, true);
                    nubVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                im9 im9Var2 = nubVar.S0;
                im9Var2.r0 = f.floatValue();
                im9Var2.invalidate();
                nubVar.S0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                nubVar.S0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                nubVar.T0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                nubVar.T0.setAlpha(an.B1(f.floatValue(), 0.0f, -1.0f));
                nubVar.T0.setScaleX(an.V1(0.8f, 1.0f, an.B1(f.floatValue(), 0.0f, -1.0f)));
                nubVar.T0.setScaleY(an.V1(0.8f, 1.0f, an.B1(f.floatValue(), 0.0f, -1.0f)));
                nubVar.T0.setTranslationY(an.Y1(an.B1(f.floatValue(), 0.0f, -1.0f), an.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    nubVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (nubVar.O1 != null) {
                    dub dubVar = nubVar.g1;
                    if (!dubVar.R1) {
                        dubVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                nubVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            nubVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        nubVar.t();
                                        nubVar.G();
                                        rtb rtbVar = nubVar.z1;
                                        if (rtbVar != null) {
                                            rtbVar.L0(1);
                                            rtbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    nubVar.l0(0, false, true);
                                    rtb rtbVar2 = nubVar.z1;
                                    if (rtbVar2 != null) {
                                        rtbVar2.L0(2);
                                        rtbVar2.V1 = true;
                                        rtbVar2.f0(true);
                                        nubVar.z1.q0 = true;
                                        break;
                                    }
                                }
                            } else {
                                nubVar.l0(0, false, true);
                                rtb rtbVar3 = nubVar.z1;
                                if (rtbVar3 != null) {
                                    rtbVar3.q0 = false;
                                    rtbVar3.L0(0);
                                    rtbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            nubVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = nubVar.c1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(nubVar.k0 == 2 ? an.M(68.0f) : an.M(64.0f) + (-(an.M(12.0f) + nubVar.g1.getEditTextHeight())));
                }
                itb itbVar2 = nubVar.h1;
                if (itbVar2 != null) {
                    int i6 = -(an.M(24.0f) + nubVar.g1.getEditTextHeight());
                    itbVar2.setTranslationY(i6 - (nubVar.d1 == null ? 0 : r1.getContentHeight() - an.M(5.0f)));
                }
                p51 p51Var2 = p51.x;
                if (p51Var2 != null && p51Var2.a == 2) {
                    p51Var2.l();
                }
                if (nubVar.g1.s0 && (itbVar = nubVar.h1) != null) {
                    itbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                osb osbVar = (osb) obj;
                vqb vqbVar4 = nubVar.O1;
                if (vqbVar4 != null) {
                    vqbVar4.E0 = osbVar;
                }
                ArrayList arrayList3 = nubVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((vqb) obj2).E0 = osbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                vqb vqbVar5 = nubVar.O1;
                if (vqbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    vqbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = nubVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((vqb) obj3).v0 = nubVar.O1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                vqb vqbVar6 = nubVar.O1;
                if (vqbVar6 != null) {
                    vqbVar6.w0 = hashSet;
                    ArrayList arrayList5 = nubVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((vqb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                vqb vqbVar7 = nubVar.O1;
                if (vqbVar7 != null) {
                    Bitmap bitmap3 = vqbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    nubVar.O1.g0 = bitmap2;
                    qsb qsbVar2 = nubVar.u0;
                    if (qsbVar2 != null) {
                        qsbVar2.K0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                nubVar.C0 = (osb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                mja mjaVar = nubVar.s0;
                nubVar.B0 = inputPeer2;
                mjaVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                mja mjaVar2 = nubVar.s0;
                nubVar.B0 = inputPeer3;
                mjaVar2.set(inputPeer3);
                break;
        }
    }
}
