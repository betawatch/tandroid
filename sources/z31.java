// default package

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z31 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z31(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                vf1 vf1Var = (vf1) obj;
                l11.u(vf1Var.getContext(), "https://fragment.com/username/" + ((wf1) vf1Var.N).e.r);
                break;
            case 2:
                ((yg1) obj).finishFragment();
                break;
            case 3:
                ((sv0) obj).run();
                break;
            case 4:
                q52 q52Var = (q52) obj;
                ywc.O0(q52Var.J, q52Var.c, q52Var.getContext());
                break;
            case 5:
                rd5 rd5Var = (rd5) obj;
                od5 od5Var = rd5Var.J;
                if (od5Var != null && (groupCallMessage = rd5Var.I) != null) {
                    ((ib5) od5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 7:
                k86 k86Var = ((c86) obj).c;
                bo0.y0(k86Var.n1, k86Var.H0, k86Var.R1, null);
                break;
            case 8:
                ((fk6) obj).p(false);
                break;
            case 9:
                break;
            case 10:
                ((ehb) obj).S1.T();
                break;
            case 11:
                k0d k0dVar = (k0d) obj;
                Activity parentActivity = k0dVar.getParentActivity();
                i = ((e) k0dVar).currentAccount;
                ywc.O0(i, k0dVar.getResourceProvider(), parentActivity);
                break;
            default:
                z0d z0dVar = (z0d) obj;
                Activity parentActivity2 = z0dVar.getParentActivity();
                i2 = ((e) z0dVar).currentAccount;
                ywc.O0(i2, z0dVar.getResourceProvider(), parentActivity2);
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 1:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 3:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 4:
                textPaint.setColor(wtb.v0(wtb.Fi, ((q52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                break;
            case 6:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 7:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                int i = wtb.Xc;
                k86 k86Var = ((c86) obj).c;
                int i2 = k86.N2;
                textPaint.setColor(wtb.v0(i, k86Var.H0));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((qq8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 10:
                textPaint.setUnderlineText(false);
                break;
            case 11:
                textPaint.setColor(((k0d) obj).getThemedColor(wtb.Fi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((z0d) obj).getThemedColor(wtb.Fi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
