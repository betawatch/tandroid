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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zfb implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ zfb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        boolean z;
        iyb iybVar;
        kgb kgbVar;
        byte b = this.a;
        int i = 0;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                jn4 jn4Var = ohbVar.s;
                float floatValue = ((Float) obj).floatValue();
                jn4Var.o = floatValue;
                jn4Var.n = jn4.f(floatValue);
                jn4Var.g();
                break;
            case 1:
                jn4 jn4Var2 = ohbVar.s;
                jn4Var2.p = ((Float) obj).floatValue();
                jn4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                wdb wdbVar = ohbVar.L1;
                if (wdbVar != null) {
                    ol.x2(wdbVar.g0);
                    ohbVar.L1.g0 = bitmap;
                    sfb sfbVar = ohbVar.r0;
                    if (sfbVar != null) {
                        sfbVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                wdb wdbVar2 = (wdb) obj;
                ohbVar.W(wdbVar2, false);
                int i2 = ohbVar.c;
                xbb O1 = zg7.s1(i2).O1();
                am6 am6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                wbb wbbVar = new wbb(O1, wdbVar2);
                boolean z2 = wdbVar2.g;
                long j = wbbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) am6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        am6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(wdbVar2.f), wbbVar);
                } else {
                    O1.c(j, wbbVar, O1.b, false);
                }
                O1.c(j, wbbVar, O1.c, true);
                if (j != ygc.h(i3).n) {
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
                        tL_peerStories.peer = zg7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                wbbVar.d();
                es7.f(i3).k(es7.y5, new Object[0]);
                if (wdbVar2.c && !wdbVar2.g) {
                    zg7.s1(i2).O1().w.b(wdbVar2);
                }
                if (wdbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(wdbVar2.a).cancelRequest(wdbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                w39 w39Var = (w39) obj;
                if (ohbVar.D0 != null) {
                    ohbVar.E0.setLink(w39Var == null ? null : w39Var.a);
                    chb chbVar = ohbVar.B0;
                    if (chbVar != null) {
                        chbVar.c.b(ohbVar.E0.E ? (w39) ohbVar.D0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                wdb wdbVar3 = ohbVar.L1;
                if (wdbVar3 != null) {
                    wdbVar3.I0 = num.intValue();
                    zg7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                w73 w73Var = ohbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                l21 l21Var = new m21(ohbVar.b, new nz((byte) 15)).a;
                WindowManager.LayoutParams layout = l21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = ohbVar.r.getWidth();
                    layout.y = (int) (ohbVar.r.getY() + ol.M(56.0f));
                    m21 m21Var = l21Var.a;
                    m21Var.getWindow().setAttributes(m21Var.b);
                }
                l21Var.setTouchable(true);
                new b41(l21Var, w73Var).G(R.raw.fire_on, 3, ol.O2(pf6.G(intValue, "StoryPeriodPremium", new Object[0]), xtb.Xc, 0, new igb(ohbVar, (byte) 2), w73Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (iybVar = ohbVar.a1) != null && iybVar.Q) {
                    iybVar.Q = false;
                    if (iybVar.F && iybVar.h == null) {
                        iybVar.H = true;
                        byb bybVar = iybVar.a;
                        if (bybVar != null) {
                            bybVar.e1(true);
                        }
                    }
                }
                ohbVar.Y0.x(2, bool.booleanValue());
                ohbVar.Z0.clearAnimation();
                op8.s(ohbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                t31 t31Var = t31.x;
                if (t31Var != null && t31Var.a == 2) {
                    t31Var.l();
                    break;
                }
                break;
            case 8:
                ohbVar.j();
                ohbVar.k();
                ohbVar.g((Runnable) obj);
                break;
            case 9:
                rm2 rm2Var = (rm2) obj;
                chb chbVar2 = ohbVar.B0;
                ohbVar.A0 = rm2Var;
                chbVar2.o(rm2Var);
                ohbVar.J0.setSelected(rm2Var);
                tgb tgbVar = ohbVar.C0;
                if (tgbVar != null) {
                    tgbVar.recordHevc = !ohbVar.B0.i();
                }
                ohbVar.H0.setDrawable(new sm2(rm2Var, false));
                ohbVar.c0(ohbVar.I0, ohbVar.J0.e, true);
                ohbVar.P0.e(true, ohbVar.B0.i() ? ohbVar.B0.getFilledProgress() : 0.0f);
                ax4 ax4Var = ohbVar.N0;
                if (ax4Var != null) {
                    ax4Var.setMultipleOnClick(ohbVar.B0.i());
                    ohbVar.N0.setMaxCount(Math.min(10, rm2.b() - ohbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                ohbVar.P = true;
                ohbVar.p(true);
                ol.e3(new go0((qic) obj, (byte) 14), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!ohbVar.Q1 && !ohbVar.R1) {
                    int intValue2 = num2.intValue();
                    ohbVar.P1 = intValue2;
                    ohbVar.p0.a(intValue2 == -1, true);
                    ohbVar.i0(ohbVar.P1 == 1 && !ohbVar.J0.e, true);
                    ohbVar.R0.a(num2.intValue());
                    eb9 eb9Var = ohbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    eb9Var.o0 = -1.0f;
                    eb9Var.p0 = z3;
                    eb9Var.invalidate();
                    if (num2.intValue() == -1) {
                        tgb tgbVar2 = ohbVar.C0;
                        if (tgbVar2 != null && tgbVar2.isDual()) {
                            ohbVar.C0.toggleDual();
                        }
                        fk5 fk5Var = ohbVar.m1;
                        if (fk5Var != null) {
                            fk5Var.f(true);
                        }
                        fk5 fk5Var2 = ohbVar.n1;
                        if (fk5Var2 != null) {
                            fk5Var2.f(true);
                        }
                        fk5 fk5Var3 = ohbVar.X0;
                        if (fk5Var3 != null) {
                            fk5Var3.f(true);
                        }
                        ohbVar.B0.o(null);
                        ohbVar.B0.b();
                        ohbVar.J0.setSelected((rm2) null);
                        tgb tgbVar3 = ohbVar.C0;
                        if (tgbVar3 != null) {
                            tgbVar3.recordHevc = !ohbVar.B0.i();
                        }
                    }
                    ohbVar.J0.a(false, true);
                    ohbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                eb9 eb9Var2 = ohbVar.P0;
                eb9Var2.o0 = f.floatValue();
                eb9Var2.invalidate();
                ohbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                ohbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                ohbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                ohbVar.Q0.setAlpha(ol.y1(f.floatValue(), 0.0f, -1.0f));
                ohbVar.Q0.setScaleX(ol.S1(0.8f, 1.0f, ol.y1(f.floatValue(), 0.0f, -1.0f)));
                ohbVar.Q0.setScaleY(ol.S1(0.8f, 1.0f, ol.y1(f.floatValue(), 0.0f, -1.0f)));
                ohbVar.Q0.setTranslationY(ol.V1(ol.y1(f.floatValue(), 0.0f, -1.0f), ol.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    ohbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (ohbVar.L1 != null) {
                    ehb ehbVar = ohbVar.d1;
                    if (!ehbVar.O1) {
                        ehbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                ohbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            ohbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        ohbVar.t();
                                        ohbVar.G();
                                        sgb sgbVar = ohbVar.w1;
                                        if (sgbVar != null) {
                                            sgbVar.S0(1);
                                            sgbVar.B0();
                                            break;
                                        }
                                    }
                                } else {
                                    ohbVar.l0(0, false, true);
                                    sgb sgbVar2 = ohbVar.w1;
                                    if (sgbVar2 != null) {
                                        sgbVar2.S0(2);
                                        sgbVar2.j2 = true;
                                        sgbVar2.n0(true);
                                        ohbVar.w1.G0 = true;
                                        break;
                                    }
                                }
                            } else {
                                ohbVar.l0(0, false, true);
                                sgb sgbVar3 = ohbVar.w1;
                                if (sgbVar3 != null) {
                                    sgbVar3.G0 = false;
                                    sgbVar3.S0(0);
                                    sgbVar3.E0(null, true);
                                    break;
                                }
                            }
                        } else {
                            ohbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = ohbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(ohbVar.h0 == 2 ? ol.M(68.0f) : ol.M(64.0f) + (-(ol.M(12.0f) + ohbVar.d1.getEditTextHeight())));
                }
                kgb kgbVar2 = ohbVar.e1;
                if (kgbVar2 != null) {
                    int i6 = -(ol.M(24.0f) + ohbVar.d1.getEditTextHeight());
                    kgbVar2.setTranslationY(i6 - (ohbVar.a1 == null ? 0 : r1.getContentHeight() - ol.M(5.0f)));
                }
                t31 t31Var2 = t31.x;
                if (t31Var2 != null && t31Var2.a == 2) {
                    t31Var2.l();
                }
                if (ohbVar.d1.p0 && (kgbVar = ohbVar.e1) != null) {
                    kgbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                qfb qfbVar = (qfb) obj;
                wdb wdbVar4 = ohbVar.L1;
                if (wdbVar4 != null) {
                    wdbVar4.E0 = qfbVar;
                }
                ArrayList arrayList3 = ohbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((wdb) obj2).E0 = qfbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                wdb wdbVar5 = ohbVar.L1;
                if (wdbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    wdbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = ohbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((wdb) obj3).v0 = ohbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                wdb wdbVar6 = ohbVar.L1;
                if (wdbVar6 != null) {
                    wdbVar6.w0 = hashSet;
                    ArrayList arrayList5 = ohbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((wdb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                wdb wdbVar7 = ohbVar.L1;
                if (wdbVar7 != null) {
                    Bitmap bitmap3 = wdbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    ohbVar.L1.g0 = bitmap2;
                    sfb sfbVar2 = ohbVar.r0;
                    if (sfbVar2 != null) {
                        sfbVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                ohbVar.z0 = (qfb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                t7a t7aVar = ohbVar.p0;
                ohbVar.y0 = inputPeer2;
                t7aVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                t7a t7aVar2 = ohbVar.p0;
                ohbVar.y0 = inputPeer3;
                t7aVar2.set(inputPeer3);
                break;
        }
    }
}
