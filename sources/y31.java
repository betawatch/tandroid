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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y31 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y31(Object obj, byte b) {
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
                ((b41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                uf1 uf1Var = (uf1) obj;
                k11.u(uf1Var.getContext(), "https://fragment.com/username/" + ((vf1) uf1Var.N).e.r);
                break;
            case 2:
                ((xg1) obj).finishFragment();
                break;
            case 3:
                ((rv0) obj).run();
                break;
            case 4:
                p52 p52Var = (p52) obj;
                xwc.O0(p52Var.J, p52Var.c, p52Var.getContext());
                break;
            case 5:
                pd5 pd5Var = (pd5) obj;
                md5 md5Var = pd5Var.J;
                if (md5Var != null && (groupCallMessage = pd5Var.I) != null) {
                    ((gb5) md5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 7:
                i86 i86Var = ((a86) obj).c;
                ao0.y0(i86Var.n1, i86Var.H0, i86Var.R1, null);
                break;
            case 8:
                ((dk6) obj).p(false);
                break;
            case 9:
                break;
            case 10:
                ((dhb) obj).S1.T();
                break;
            case 11:
                j0d j0dVar = (j0d) obj;
                Activity parentActivity = j0dVar.getParentActivity();
                i = ((e) j0dVar).currentAccount;
                xwc.O0(i, j0dVar.getResourceProvider(), parentActivity);
                break;
            default:
                y0d y0dVar = (y0d) obj;
                Activity parentActivity2 = y0dVar.getParentActivity();
                i2 = ((e) y0dVar).currentAccount;
                xwc.O0(i2, y0dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(wtb.v0(wtb.Fi, ((p52) obj).c));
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
                i86 i86Var = ((a86) obj).c;
                int i2 = i86.N2;
                textPaint.setColor(wtb.v0(i, i86Var.H0));
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((pq8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 10:
                textPaint.setUnderlineText(false);
                break;
            case 11:
                textPaint.setColor(((j0d) obj).getThemedColor(wtb.Fi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((y0d) obj).getThemedColor(wtb.Fi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
