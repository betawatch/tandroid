// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v53 extends xn6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ mse f;
    public final /* synthetic */ ase[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v53(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, mse mseVar, ase[] aseVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = mseVar;
        this.h = aseVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        fwe.X(textView, eve.d5, null);
        qm8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((md6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, f2i.d(-1, -1.0f, (md6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        fwe.X(textView2, eve.h5, null);
        qm8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((md6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, f2i.d(-2, -1.0f, (md6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        d01 d01Var = new d01(activity);
        this.c = d01Var;
        d01Var.setReportChanges(true);
        d01Var.setDelegate(new kg4(this));
        d01Var.setImportantForAccessibility(2);
        addView(d01Var, f2i.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(d01Var.getSeekBarAccessibilityDelegate());
    }
}
