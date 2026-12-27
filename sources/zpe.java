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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zpe extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public foe n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        ype ypeVar = new ype(getContext(), this.n, i);
        ypeVar.a = str2;
        int M = an.q.x - an.M(120.0f);
        TextView textView = ypeVar.c;
        StaticLayout c = yib.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        ypeVar.b.setImageResource(i);
        hashMap.put(str2, ypeVar);
        if (this.e) {
            this.b.add(ypeVar);
        } else {
            this.f = true;
            addView(ypeVar, hyg.t(-2, -2, 1, 4, 0, 0, 4));
        }
    }

    public final CharSequence b(String str) {
        return str == null ? "" : TextUtils.ellipsize(str, this.r, an.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        ype ypeVar = (ype) this.a.remove(str);
        this.n.m.remove(ypeVar);
        if (ypeVar != null) {
            if (!this.e) {
                this.f = true;
                removeView(ypeVar);
            } else {
                if (this.b.remove(ypeVar)) {
                    return;
                }
                this.c.add(ypeVar);
            }
        }
    }

    public int getChildsHight() {
        int childCount = getChildCount();
        return dd9.x(32.0f, childCount, childCount > 0 ? an.M(16.0f) : 0);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
