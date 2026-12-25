// default package

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y51 extends ClickableSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y51(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        qh7 qh7Var;
        GroupCallMessage groupCallMessage;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b61) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                break;
            case 1:
                wh1 wh1Var = (wh1) obj;
                k31.u(wh1Var.getContext(), "https://fragment.com/username/" + ((xh1) wh1Var.Q).e.r);
                break;
            case 2:
                ((yi1) obj).finishFragment();
                break;
            case 3:
                ((jy0) obj).run();
                break;
            case 4:
                r72 r72Var = (r72) obj;
                ycd.Y0(r72Var.M, r72Var.c, r72Var.getContext());
                break;
            case 5:
                vh4 vh4Var = (vh4) obj;
                rh4 rh4Var = vh4Var.T;
                if (rh4Var != null && (qh7Var = vh4Var.U) != null) {
                    j08 j08Var = (j08) rh4Var;
                    if (j08Var.q3 == 0) {
                        w18 w18Var = j08Var.F3.t0;
                        TLRPC.Message message = qh7Var.k;
                        w18Var.getClass();
                        String g = w18.g(message);
                        HashSet hashSet = w18Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        w18Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                gm5 gm5Var = (gm5) obj;
                dm5 dm5Var = gm5Var.M;
                if (dm5Var != null && (groupCallMessage = gm5Var.L) != null) {
                    ((xj5) dm5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                ph6 ph6Var = ((hh6) obj).c;
                bq0.z0(ph6Var.q1, ph6Var.K0, ph6Var.U1, null);
                break;
            case 9:
                ((nt6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((kub) obj).V1.T();
                break;
            case 12:
                kgd kgdVar = (kgd) obj;
                Activity parentActivity = kgdVar.getParentActivity();
                i = ((e) kgdVar).currentAccount;
                ycd.Y0(i, kgdVar.getResourceProvider(), parentActivity);
                break;
            default:
                ahd ahdVar = (ahd) obj;
                Activity parentActivity2 = ahdVar.getParentActivity();
                i2 = ((e) ahdVar).currentAccount;
                ycd.Y0(i2, ahdVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(d7c.u0(d7c.xi, ((r72) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(d7c.u0(d7c.D6, ((vh4) obj).b));
                textPaint.setUnderlineText(false);
                break;
            case 6:
                break;
            case 7:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                int i = d7c.Rc;
                ph6 ph6Var = ((hh6) obj).c;
                int i2 = ph6.Q2;
                textPaint.setColor(d7c.u0(i, ph6Var.K0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((n19) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((kgd) obj).getThemedColor(d7c.xi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((ahd) obj).getThemedColor(d7c.xi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
