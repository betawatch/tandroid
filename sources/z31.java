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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        e97 e97Var;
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
                uf1 uf1Var = (uf1) obj;
                l11.u(uf1Var.getContext(), "https://fragment.com/username/" + ((vf1) uf1Var.N).e.r);
                break;
            case 2:
                ((xg1) obj).finishFragment();
                break;
            case 3:
                ((sv0) obj).run();
                break;
            case 4:
                p52 p52Var = (p52) obj;
                pyc.O0(p52Var.J, p52Var.c, p52Var.getContext());
                break;
            case 5:
                ic4 ic4Var = (ic4) obj;
                ec4 ec4Var = ic4Var.P;
                if (ec4Var != null && (e97Var = ic4Var.Q) != null) {
                    gr7 gr7Var = (gr7) ec4Var;
                    if (gr7Var.n3 == 0) {
                        ts7 ts7Var = gr7Var.E3.o0;
                        TLRPC.Message message = e97Var.k;
                        ts7Var.getClass();
                        String g = ts7.g(message);
                        HashSet hashSet = ts7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        ts7Var.b.a(message);
                        break;
                    }
                }
                break;
            case 6:
                zd5 zd5Var = (zd5) obj;
                wd5 wd5Var = zd5Var.J;
                if (wd5Var != null && (groupCallMessage = zd5Var.I) != null) {
                    ((qb5) wd5Var).a(groupCallMessage);
                    break;
                }
                break;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                break;
            case 8:
                u86 u86Var = ((m86) obj).c;
                bo0.y0(u86Var.n1, u86Var.H0, u86Var.R1, null);
                break;
            case 9:
                ((pk6) obj).p(false);
                break;
            case 10:
                break;
            case 11:
                ((rib) obj).S1.T();
                break;
            case 12:
                x1d x1dVar = (x1d) obj;
                Activity parentActivity = x1dVar.getParentActivity();
                i = ((e) x1dVar).currentAccount;
                pyc.O0(i, x1dVar.getResourceProvider(), parentActivity);
                break;
            default:
                n2d n2dVar = (n2d) obj;
                Activity parentActivity2 = n2dVar.getParentActivity();
                i2 = ((e) n2dVar).currentAccount;
                pyc.O0(i2, n2dVar.getResourceProvider(), parentActivity2);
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
                textPaint.setColor(lvb.v0(lvb.Fi, ((p52) obj).c));
                textPaint.setUnderlineText(false);
                break;
            case 5:
                textPaint.setColor(lvb.v0(lvb.J6, ((ic4) obj).b));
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
                int i = lvb.Xc;
                u86 u86Var = ((m86) obj).c;
                int i2 = u86.N2;
                textPaint.setColor(lvb.v0(i, u86Var.H0));
                break;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((zr8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    break;
                }
                break;
            case 11:
                textPaint.setUnderlineText(false);
                break;
            case 12:
                textPaint.setColor(((x1d) obj).getThemedColor(lvb.Fi));
                textPaint.setUnderlineText(false);
                break;
            default:
                textPaint.setColor(((n2d) obj).getThemedColor(lvb.Fi));
                textPaint.setUnderlineText(false);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
