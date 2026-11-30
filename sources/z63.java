// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z63 extends eo6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ fpb f;
    public final /* synthetic */ tob[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z63(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, fpb fpbVar, tob[] tobVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = fpbVar;
        this.h = tobVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        vsb.X(textView, xrb.j5, null);
        tn8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((xd6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, rwe.d(-1, -1.0f, (xd6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        vsb.X(textView2, xrb.n5, null);
        tn8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((xd6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, rwe.d(-2, -1.0f, (xd6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        cz0 cz0Var = new cz0(activity);
        this.c = cz0Var;
        cz0Var.setReportChanges(true);
        cz0Var.setDelegate(new bj4(this, (byte) 15));
        cz0Var.setImportantForAccessibility(2);
        addView(cz0Var, rwe.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(cz0Var.getSeekBarAccessibilityDelegate());
    }
}
