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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xtf extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public isf n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        wtf wtfVar = new wtf(getContext(), this.n, i);
        wtfVar.a = str2;
        int M = pm.q.x - pm.M(120.0f);
        TextView textView = wtfVar.c;
        StaticLayout c = pya.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        wtfVar.b.setImageResource(i);
        hashMap.put(str2, wtfVar);
        if (this.e) {
            this.b.add(wtfVar);
        } else {
            this.f = true;
            addView(wtfVar, f2i.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, pm.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        wtf wtfVar = (wtf) this.a.remove(str);
        this.n.m.remove(wtfVar);
        if (wtfVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(wtfVar);
            } else {
                if (this.b.remove(wtfVar)) {
                    return;
                }
                this.c.add(wtfVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return s98.w(32.0f, childCount, childCount > 0 ? pm.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
