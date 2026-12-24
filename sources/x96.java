// default package

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x96 extends FrameLayout {
    public TextView a;

    public void setCellHeight(int i) {
        setLayoutParams(new ViewGroup.LayoutParams(bm.M(54.0f), i));
    }

    public void setLetter(String str) {
        this.a.setText(str.toUpperCase());
    }

    public void setLetterProgress(float f) {
        TextView textView = this.a;
        textView.setAlpha(f);
        float f2 = (0.4f * f) + 0.6f;
        textView.setScaleX(f2);
        textView.setScaleY(f2);
        textView.setTranslationX((1.0f - f) * (-bm.M(10.0f)));
    }

    public void setLetterTextSize(float f) {
        this.a.setTextSize(1, f);
    }
}
