// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w63 extends bn6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ xnb f;
    public final /* synthetic */ lnb[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w63(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, xnb xnbVar, lnb[] lnbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = xnbVar;
        this.h = lnbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        nrb.X(textView, pqb.j5, null);
        km8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((sc6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, que.d(-1, -1.0f, (sc6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        nrb.X(textView2, pqb.n5, null);
        km8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((sc6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, que.d(-2, -1.0f, (sc6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        cz0 cz0Var = new cz0(activity);
        this.c = cz0Var;
        cz0Var.setReportChanges(true);
        cz0Var.setDelegate(new hk4(this, (byte) 15));
        cz0Var.setImportantForAccessibility(2);
        addView(cz0Var, que.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(cz0Var.getSeekBarAccessibilityDelegate());
    }
}
