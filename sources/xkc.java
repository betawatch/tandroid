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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xkc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xkc(int i, glc[] glcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = glcVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        pwc pwcVar;
        CharSequence text;
        byte b = this.a;
        byte b2 = 5;
        Object[] objArr = 0;
        byte b3 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (glc[]) obj);
                break;
            case 1:
                ((lrc) obj).w.C0(i);
                break;
            case 2:
                etc etcVar = (etc) obj;
                etcVar.G.setSignalBarCount(i);
                ovc ovcVar = etcVar.w;
                if (i <= 1) {
                    if (ovcVar.W != 3) {
                        ovcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(ovcVar.I, dv7.d4);
                        ovcVar.P = ofInt;
                        ofInt.addUpdateListener(new lvc(ovcVar, (byte) 2));
                        ovcVar.P.setDuration(500L);
                        ovcVar.P.start();
                    }
                    etcVar.G.c(true);
                    break;
                } else {
                    if (ovcVar.W != 2) {
                        ovcVar.W = 2;
                        ovcVar.c();
                        ValueAnimator valueAnimator = ovcVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            ovcVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(ovcVar.I, 0);
                        ovcVar.P = ofInt2;
                        ofInt2.addUpdateListener(new lvc(ovcVar, (byte) 0));
                        ovcVar.P.setDuration(500L);
                        ovcVar.P.start();
                    }
                    etcVar.G.c(false);
                    break;
                }
            case 3:
                pwc pwcVar2 = (pwc) obj;
                mwc mwcVar = pwcVar2.a;
                if (pwcVar2.s0) {
                    if (i == 0) {
                        String trim = mwcVar.n.trim();
                        if (!trim.isEmpty()) {
                            mf4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = mwcVar.b;
                            mwcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.W7;
                            chatActivityEnterView.K2(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = mwcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            mf4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = mwcVar.b;
                            mwcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i3 = ChatActivityEnterView.W7;
                            chatActivityEnterView2.K2(trim2, new xw1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = mwcVar.b;
                                if (mwcVar.c == 2) {
                                    cVar3.e();
                                    kw1 kw1Var = cVar3.a.E3;
                                    if (kw1Var != null) {
                                        kw1Var.presentFragment(new fxa());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = pwcVar2.i1;
                                float f = rectF.left;
                                float f2 = rectF.top;
                                float f3 = pwcVar2.m1;
                                new RectF(f, f2 + f3, rectF.right, rectF.bottom + f3);
                                if (!mwcVar.n.trim().isEmpty() && (pwcVar = mwcVar.h) != null) {
                                    c cVar4 = mwcVar.b;
                                    fwc fwcVar = new fwc(mwcVar, b3);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF2 = new RectF();
                                        pwcVar.l(rectF2);
                                        nwc nwcVar = new nwc(pwcVar, pwcVar.getContext(), b3);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + pwcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + pwcVar.getTop());
                                        nwcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(nwcVar, layoutParams);
                                        nwcVar.post(new ig7((Object) cVar4, (Object) nwcVar, (Object) new fid(pwcVar, (byte) 19), (Object) fwcVar, (Object) pwcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (mwcVar.h != null && mwcVar.c == 2) {
                            String[] P = DictationAsr.P();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(kh6.M0(2131744926, null));
                            boolean A = DictationAsr.A();
                            int i4 = A ? 0 : -1;
                            for (int i5 = 0; i5 < P.length; i5++) {
                                arrayList.add(lp3.t(P[i5]));
                                if (!A && i4 < 0 && DictationAsr.E(P[i5])) {
                                    i4 = i5 + 1;
                                }
                            }
                            hwc hwcVar = new hwc(mwcVar, P, b3);
                            c cVar5 = mwcVar.b;
                            pwc pwcVar3 = mwcVar.h;
                            ArrayList w = mwc.w(P, A, hwcVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(pwcVar3.T);
                                if (!rectF3.isEmpty()) {
                                    nwc nwcVar2 = new nwc(pwcVar3, pwcVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + pwcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + pwcVar3.getTop());
                                    nwcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(nwcVar2, layoutParams2);
                                    nwcVar2.post(new ou(cVar5, nwcVar2, new xu9((Object) pwcVar3, (byte) 14), arrayList, w, i4, hwcVar));
                                    break;
                                }
                            }
                        }
                    } else if (mwcVar.c == 3 && mwcVar.h != null && mwcVar.H != null) {
                        mf4.b("VoiceLive: review: back to the text before the style");
                        mwcVar.n = mwcVar.H;
                        mwcVar.H = null;
                        mwcVar.h.setStyleIcon(null);
                        mwcVar.h.setStyleLabel(null);
                        mwcVar.h.r(mwcVar.n);
                        break;
                    }
                }
                break;
            case 4:
                qzc qzcVar = (qzc) obj;
                bm.f3(new u1c(qzcVar, i, qzc.k(qzcVar.R, i), b2));
                break;
            case 5:
                v0d v0dVar = (v0d) obj;
                if (v0dVar.r && !v0dVar.y && i == v0dVar.l0) {
                    v0dVar.postDelayed(v0dVar.m0, 500L);
                    break;
                }
                break;
            case 6:
                w1d w1dVar = (w1d) obj;
                ArrayList arrayList2 = w1dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) w1dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i6 = 0; i < arrayList2.size() && i6 < split.length; i6++) {
                            ((d4d) arrayList2.get(i)).setText(split[i6]);
                            i++;
                        }
                        w1dVar.d0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                i3d i3dVar = (i3d) obj;
                if (!i3dVar.r && i == i3dVar.K) {
                    i3dVar.M = false;
                    i3dVar.a.h3.O(true);
                    break;
                }
                break;
            case 8:
                p7d p7dVar = (p7d) obj;
                doc docVar = p7dVar.a;
                if (i == -1) {
                    if (docVar.c0()) {
                        docVar.f0();
                        p7dVar.n();
                    }
                    p7dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (p7dVar.L) {
                        p7dVar.L = false;
                        docVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && docVar.c0()) {
                    p7dVar.L = true;
                    docVar.f0();
                    p7dVar.n();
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

    public /* synthetic */ xkc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
