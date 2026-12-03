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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ywc.O0(p52Var.J, p52Var.c, p52Var.getContext());
                break;
            case 5:
                qd5 qd5Var = (qd5) obj;
                nd5 nd5Var = qd5Var.J;
                if (nd5Var != null && (groupCallMessage = qd5Var.I) != null) {
                    ((hb5) nd5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 7:
                j86 j86Var = ((b86) obj).c;
                ao0.y0(j86Var.n1, j86Var.H0, j86Var.R1, null);
                break;
            case 8:
                ((ek6) obj).p(false);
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
                textPaint.setColor(xtb.v0(xtb.Fi, ((p52) obj).c));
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
                int i = xtb.Xc;
                j86 j86Var = ((b86) obj).c;
                int i2 = j86.N2;
                textPaint.setColor(xtb.v0(i, j86Var.H0));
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
                textPaint.setColor(((k0d) obj).getThemedColor(xtb.Fi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((z0d) obj).getThemedColor(xtb.Fi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
