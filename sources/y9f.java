// default package

import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y9f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y9f(int i, yjf[] yjfVarArr) {
        this.a = (byte) 3;
        this.b = i;
        this.c = yjfVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ywf ywfVar;
        CharSequence text;
        byte b = this.a;
        byte b2 = 24;
        Object[] objArr = 0;
        byte b3 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                paf pafVar = (paf) obj;
                if (i == pafVar.R1) {
                    if (pafVar.N1) {
                        pafVar.dismiss();
                        break;
                    } else {
                        iaf iafVar = pafVar.v1.f;
                        String str = pafVar.u1;
                        pafVar.t1 = str;
                        iafVar.setText(paf.H0(str, null, null));
                        break;
                    }
                }
                break;
            case 1:
                zaf zafVar = (zaf) obj;
                zafVar.V0();
                zafVar.a2 = i;
                paf.P0(zafVar.Z1);
                zafVar.W0();
                break;
            case 2:
                hcf hcfVar = (hcf) obj;
                za zaVar = hcfVar.a;
                if (zaVar != null) {
                    zaVar.k1(new qi(hcfVar, i, b2));
                    break;
                }
                break;
            case 3:
                Utilities.v(i + 1, (yjf[]) obj);
                break;
            case 4:
                ((trf) obj).w.E0(i);
                break;
            case 5:
                mtf mtfVar = (mtf) obj;
                mtfVar.J.setSignalBarCount(i);
                wvf wvfVar = mtfVar.w;
                if (i <= 1) {
                    if (wvfVar.c0 != 3) {
                        wvfVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(wvfVar.L, ws7.d4);
                        wvfVar.S = ofInt;
                        ofInt.addUpdateListener(new uvf(wvfVar, (byte) 2));
                        wvfVar.S.setDuration(500L);
                        wvfVar.S.start();
                    }
                    mtfVar.J.c(true);
                    break;
                } else {
                    if (wvfVar.c0 != 2) {
                        wvfVar.c0 = 2;
                        wvfVar.c();
                        ValueAnimator valueAnimator = wvfVar.S;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            wvfVar.S.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(wvfVar.L, 0);
                        wvfVar.S = ofInt2;
                        ofInt2.addUpdateListener(new uvf(wvfVar, (byte) 0));
                        wvfVar.S.setDuration(500L);
                        wvfVar.S.start();
                    }
                    mtfVar.J.c(false);
                    break;
                }
            case 6:
                ywf ywfVar2 = (ywf) obj;
                vwf vwfVar = ywfVar2.a;
                if (ywfVar2.v0) {
                    if (i == 0) {
                        String trim = vwfVar.n.trim();
                        if (!trim.isEmpty()) {
                            qe4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = vwfVar.b;
                            vwfVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.r3(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = vwfVar.n.trim();
                        if (!trim2.isEmpty()) {
                            qe4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = vwfVar.b;
                            vwfVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.r3(trim2, new jv1(chatActivityEnterView2, b2));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = vwfVar.b;
                                if (vwfVar.c == 2) {
                                    cVar3.e();
                                    wu1 wu1Var = cVar3.a.H3;
                                    if (wu1Var != null) {
                                        wu1Var.presentFragment(new asa());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = ywfVar2.l1;
                                float f3 = rectF.left;
                                float f4 = rectF.top;
                                float f5 = ywfVar2.p1;
                                new RectF(f3, f4 + f5, rectF.right, rectF.bottom + f5);
                                if (!vwfVar.n.trim().isEmpty() && (ywfVar = vwfVar.h) != null) {
                                    c cVar4 = vwfVar.b;
                                    nwf nwfVar = new nwf(vwfVar, b3);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.H3 != null) {
                                        RectF rectF2 = new RectF();
                                        ywfVar.l(rectF2);
                                        wwf wwfVar = new wwf(ywfVar, ywfVar.getContext(), b3);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + ywfVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + ywfVar.getTop());
                                        wwfVar.setAlpha(0.0f);
                                        chatActivityEnterView3.e2.addView(wwfVar, layoutParams);
                                        wwfVar.post(new vd7((Object) cVar4, (Object) wwfVar, (Object) new tm6(ywfVar, (byte) 16), (Object) nwfVar, (Object) ywfVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (vwfVar.h != null && vwfVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(rf6.M0(2131744754, null));
                            boolean M = DictationAsr.M();
                            int i2 = M ? 0 : -1;
                            for (int i3 = 0; i3 < c0.length; i3++) {
                                arrayList.add(xo3.u(c0[i3]));
                                if (!M && i2 < 0 && DictationAsr.Q(c0[i3])) {
                                    i2 = i3 + 1;
                                }
                            }
                            owf owfVar = new owf(vwfVar, c0, b3);
                            c cVar5 = vwfVar.b;
                            ywf ywfVar3 = vwfVar.h;
                            ArrayList z = vwf.z(c0, M, owfVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(ywfVar3.W);
                                if (!rectF3.isEmpty()) {
                                    wwf wwfVar2 = new wwf(ywfVar3, ywfVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + ywfVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + ywfVar3.getTop());
                                    wwfVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.e2.addView(wwfVar2, layoutParams2);
                                    wwfVar2.post(new cv(cVar5, wwfVar2, new dig(ywfVar3), arrayList, z, i2, owfVar));
                                    break;
                                }
                            }
                        }
                    } else if (vwfVar.c == 3 && vwfVar.h != null && vwfVar.N != null) {
                        qe4.b("VoiceLive: review: back to the text before the style");
                        vwfVar.n = vwfVar.N;
                        vwfVar.N = null;
                        vwfVar.h.setStyleIcon(null);
                        vwfVar.h.setStyleLabel(null);
                        vwfVar.h.r(vwfVar.n);
                        break;
                    }
                }
                break;
            case 7:
                yzf yzfVar = (yzf) obj;
                pm.h3(new i0f((Object) yzfVar, i, (Object) yzf.k(yzfVar.R, i), (byte) 8));
                break;
            case 8:
                b1g b1gVar = (b1g) obj;
                if (b1gVar.r && !b1gVar.y && i == b1gVar.o0) {
                    b1gVar.postDelayed(b1gVar.p0, 500L);
                    break;
                }
                break;
            case 9:
                c2g c2gVar = (c2g) obj;
                ArrayList arrayList2 = c2gVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) c2gVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i4 = 0; i < arrayList2.size() && i4 < split.length; i4++) {
                            ((d4g) arrayList2.get(i)).setText(split[i4]);
                            i++;
                        }
                        c2gVar.k0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 10:
                m3g m3gVar = (m3g) obj;
                if (!m3gVar.r && i == m3gVar.N) {
                    m3gVar.P = false;
                    m3gVar.a.j3.O(true);
                    break;
                }
                break;
            case 11:
                n7g n7gVar = (n7g) obj;
                bof bofVar = n7gVar.a;
                if (i == -1) {
                    if (bofVar.c0()) {
                        bofVar.f0();
                        n7gVar.n();
                    }
                    n7gVar.N = false;
                    break;
                } else if (i == 1) {
                    if (n7gVar.O) {
                        n7gVar.O = false;
                        bofVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && bofVar.c0()) {
                    n7gVar.O = true;
                    bofVar.f0();
                    n7gVar.n();
                    break;
                }
                break;
            default:
                try {
                    ((z) obj).h(i);
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }

    public /* synthetic */ y9f(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
