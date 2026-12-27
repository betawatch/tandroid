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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vfe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vfe(int i, ege[] egeVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = egeVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ate ateVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (ege[]) obj);
                break;
            case 1:
                ((pne) obj).w.E0(i);
                break;
            case 2:
                jpe jpeVar = (jpe) obj;
                jpeVar.J.setSignalBarCount(i);
                xre xreVar = jpeVar.w;
                if (i <= 1) {
                    if (xreVar.c0 != 3) {
                        xreVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(xreVar.L, q28.d4);
                        xreVar.S = ofInt;
                        ofInt.addUpdateListener(new vre(xreVar, (byte) 2));
                        xreVar.S.setDuration(500L);
                        xreVar.S.start();
                    }
                    jpeVar.J.c(true);
                    break;
                } else {
                    if (xreVar.c0 != 2) {
                        xreVar.c0 = 2;
                        xreVar.c();
                        ValueAnimator valueAnimator = xreVar.S;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            xreVar.S.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(xreVar.L, 0);
                        xreVar.S = ofInt2;
                        ofInt2.addUpdateListener(new vre(xreVar, (byte) 0));
                        xreVar.S.setDuration(500L);
                        xreVar.S.start();
                    }
                    jpeVar.J.c(false);
                    break;
                }
            case 3:
                ate ateVar2 = (ate) obj;
                xse xseVar = ateVar2.a;
                if (ateVar2.v0) {
                    if (i == 0) {
                        String trim = xseVar.n.trim();
                        if (!trim.isEmpty()) {
                            lk4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = xseVar.b;
                            xseVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.p3(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = xseVar.n.trim();
                        if (!trim2.isEmpty()) {
                            lk4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = xseVar.b;
                            xseVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.p3(trim2, new ey1(chatActivityEnterView2, (byte) 24));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = xseVar.b;
                                if (xseVar.c == 2) {
                                    cVar3.e();
                                    qx1 qx1Var = cVar3.a.H3;
                                    if (qx1Var != null) {
                                        qx1Var.presentFragment(new a7b());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = ateVar2.l1;
                                float f3 = rectF.left;
                                float f4 = rectF.top;
                                float f5 = ateVar2.p1;
                                new RectF(f3, f4 + f5, rectF.right, rectF.bottom + f5);
                                if (!xseVar.n.trim().isEmpty() && (ateVar = xseVar.h) != null) {
                                    c cVar4 = xseVar.b;
                                    ose oseVar = new ose(xseVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.H3 != null) {
                                        RectF rectF2 = new RectF();
                                        ateVar.l(rectF2);
                                        yse yseVar = new yse(ateVar, ateVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + ateVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + ateVar.getTop());
                                        yseVar.setAlpha(0.0f);
                                        chatActivityEnterView3.e2.addView(yseVar, layoutParams);
                                        yseVar.post(new jn7((Object) cVar4, (Object) yseVar, (Object) new h3a((Object) ateVar, (byte) 20), (Object) oseVar, (Object) ateVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (xseVar.h != null && xseVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(oo6.M0(2131744789, null));
                            boolean M = DictationAsr.M();
                            int i2 = M ? 0 : -1;
                            for (int i3 = 0; i3 < c0.length; i3++) {
                                arrayList.add(mt3.t(c0[i3]));
                                if (!M && i2 < 0 && DictationAsr.Q(c0[i3])) {
                                    i2 = i3 + 1;
                                }
                            }
                            qse qseVar = new qse(xseVar, c0, b2);
                            c cVar5 = xseVar.b;
                            ate ateVar3 = xseVar.h;
                            ArrayList z = xse.z(c0, M, qseVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(ateVar3.W);
                                if (!rectF3.isEmpty()) {
                                    yse yseVar2 = new yse(ateVar3, ateVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + ateVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + ateVar3.getTop());
                                    yseVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.e2.addView(yseVar2, layoutParams2);
                                    yseVar2.post(new pv(cVar5, yseVar2, new jb5(ateVar3), arrayList, z, i2, qseVar));
                                    break;
                                }
                            }
                        }
                    } else if (xseVar.c == 3 && xseVar.h != null && xseVar.N != null) {
                        lk4.b("VoiceLive: review: back to the text before the style");
                        xseVar.n = xseVar.N;
                        xseVar.N = null;
                        xseVar.h.setStyleIcon(null);
                        xseVar.h.setStyleLabel(null);
                        xseVar.h.r(xseVar.n);
                        break;
                    }
                }
                break;
            case 4:
                dwe dweVar = (dwe) obj;
                an.h3(new ktd((Object) dweVar, i, (Object) dwe.k(dweVar.R, i), (byte) 9));
                break;
            case 5:
                gxe gxeVar = (gxe) obj;
                if (gxeVar.r && !gxeVar.y && i == gxeVar.o0) {
                    gxeVar.postDelayed(gxeVar.p0, 500L);
                    break;
                }
                break;
            case 6:
                kye kyeVar = (kye) obj;
                ArrayList arrayList2 = kyeVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) kyeVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i4 = 0; i < arrayList2.size() && i4 < split.length; i4++) {
                            ((p0f) arrayList2.get(i)).setText(split[i4]);
                            i++;
                        }
                        kyeVar.l0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                vze vzeVar = (vze) obj;
                if (!vzeVar.r && i == vzeVar.N) {
                    vzeVar.P = false;
                    vzeVar.a.j3.O(true);
                    break;
                }
                break;
            case 8:
                a4f a4fVar = (a4f) obj;
                cke ckeVar = a4fVar.a;
                if (i == -1) {
                    if (ckeVar.c0()) {
                        ckeVar.f0();
                        a4fVar.n();
                    }
                    a4fVar.N = false;
                    break;
                } else if (i == 1) {
                    if (a4fVar.O) {
                        a4fVar.O = false;
                        ckeVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && ckeVar.c0()) {
                    a4fVar.O = true;
                    ckeVar.f0();
                    a4fVar.n();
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

    public /* synthetic */ vfe(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
