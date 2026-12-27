// default package

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yn0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yn0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        a aVar;
        switch (this.a) {
            case 0:
                ((eo0) this.b).getOutline(outline);
                break;
            case 1:
                pga pgaVar = (pga) this.b;
                iu0 iu0Var = (iu0) pgaVar.c;
                RectF rectF = (RectF) pgaVar.b;
                d93 d93Var = iu0.I;
                iu0Var.q0(rectF);
                dr drVar = iu0Var.s;
                if (drVar != null) {
                    float height = ((RectF) drVar.a).height() / 2.0f;
                    float u0 = iu0Var.u0();
                    r6 = Math.min(an.V1(height, u0, iu0Var.x), Math.max(height, u0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((mc1) this.b).d);
                break;
            case 3:
                rx1 rx1Var = (rx1) this.b;
                ImageReceiver imageReceiver = (ImageReceiver) view.getTag(R.id.parent_tag);
                if (imageReceiver != null) {
                    int[] iArr = imageReceiver.a1;
                    int i = 0;
                    for (int i2 = 0; i2 < 4; i2++) {
                        i = Math.max(i, iArr[i2]);
                    }
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), i);
                    break;
                } else {
                    outline.setOval(0, 0, an.g3(rx1Var.p8(), pxa.B0), an.g3(rx1Var.p8(), pxa.B0));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                t42 t42Var = chatAttachAlertPhotoLayout.d;
                float f = t42Var.S1[1];
                je1 je1Var = t42Var.J4;
                int min = (int) Math.min((t42Var.d.getTranslationY() + (f - (je1Var != null ? je1Var.d() + an.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.q0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.s0) {
                    min = an.Y1(chatAttachAlertPhotoLayout.t0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.s0;
                if (z) {
                    RectF rectF2 = an.P;
                    rectF2.set(kl4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.v0(view)), chatAttachAlertPhotoLayout.O1, Math.min(chatAttachAlertPhotoLayout.N1, chatAttachAlertPhotoLayout.u0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                    int M = an.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.o0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
                break;
            case 5:
                int M2 = an.M(16.0f);
                g92 g92Var = (g92) this.b;
                if (!(view.getTag() instanceof Integer) || g92Var.O(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                if (((s) this.b).Y1 != null) {
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                    break;
                } else {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                    break;
                }
            case 7:
                outline.setRoundRect(0, ((ri7) this.b).a0 + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), an.M(8.0f));
                break;
            case 8:
                int M3 = an.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) this.b)).actionBar;
                outline.setRoundRect(M3, an.M(12.0f) + aVar.getBottom(), view.getWidth() - an.M(12.0f), an.M(16.0f) + view.getMeasuredHeight(), an.M(16.0f));
                break;
            case 9:
                gqe gqeVar = (gqe) this.b;
                float f2 = gqeVar.U;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), gqeVar.U);
                        break;
                    }
                } else if (gqeVar.Q) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), gqeVar.Q ? an.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                xse xseVar = (xse) this.b;
                float f3 = xseVar.b;
                float f4 = xseVar.S;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) xseVar.R, (int) (view.getMeasuredWidth() - xseVar.S), (int) (view.getMeasuredHeight() - xseVar.R));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) xseVar.R, (int) (view.getMeasuredWidth() - xseVar.S), (int) (view.getMeasuredHeight() - xseVar.R), xseVar.b);
                    break;
                }
        }
    }
}
