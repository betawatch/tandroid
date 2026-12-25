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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v6d extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public d5d n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        u6d u6dVar = new u6d(getContext(), this.n, i);
        u6dVar.a = str2;
        int M = cn.q.x - cn.M(120.0f);
        TextView textView = u6dVar.c;
        StaticLayout c = fjb.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        u6dVar.b.setImageResource(i);
        hashMap.put(str2, u6dVar);
        if (this.e) {
            this.b.add(u6dVar);
        } else {
            this.f = true;
            addView(u6dVar, eff.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, cn.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        u6d u6dVar = (u6d) this.a.remove(str);
        this.n.m.remove(u6dVar);
        if (u6dVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(u6dVar);
            } else {
                if (this.b.remove(u6dVar)) {
                    return;
                }
                this.c.add(u6dVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return hd9.x(32.0f, childCount, childCount > 0 ? cn.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
