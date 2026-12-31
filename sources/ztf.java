// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ztf extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public ksf n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        ytf ytfVar = new ytf(getContext(), this.n, i);
        ytfVar.a = str2;
        int M = pm.q.x - pm.M(120.0f);
        TextView textView = ytfVar.c;
        StaticLayout c = o3b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        ytfVar.b.setImageResource(i);
        hashMap.put(str2, ytfVar);
        if (this.e) {
            this.b.add(ytfVar);
        } else {
            this.f = true;
            addView(ytfVar, g2i.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, pm.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        ytf ytfVar = (ytf) this.a.remove(str);
        this.n.m.remove(ytfVar);
        if (ytfVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(ytfVar);
            } else {
                if (this.b.remove(ytfVar)) {
                    return;
                }
                this.c.add(ytfVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return dd8.x(32.0f, childCount, childCount > 0 ? pm.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
