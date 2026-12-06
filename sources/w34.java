// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w34 extends be9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ w44 G;
    public final r34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public v34 y;

    public w34(w44 w44Var, Context context) {
        this.G = w44Var;
        r34 r34Var = new r34(context, w44Var.d1, new ga2(this, (byte) 25), new ow3(this, (byte) 4), w44Var.a2);
        this.c = r34Var;
        r34Var.setPadding(ul.M(10.0f), 0, ul.M(10.0f), ul.M(5.0f));
        r34Var.setClipToPadding(false);
        r34Var.h3.r = false;
        r34Var.setNestedScrollingEnabled(false);
        r34Var.setDrawSelection(false);
        r34Var.setOnTouchListener(new s34(this, (byte) 0));
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        w44 w44Var = this.G;
        j34 j34Var = w44Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            ie9 adapter = j34Var.getAdapter();
            g34 g34Var = w44Var.S;
            if (adapter != g34Var) {
                j34Var.setAdapter(g34Var);
                this.E = false;
            }
            this.d = 0L;
            w44Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        v34 v34Var = this.y;
        if (v34Var != null) {
            ul.r(v34Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        w44Var.W.d(true);
        v34 v34Var2 = new v34(this);
        this.y = v34Var2;
        ul.f3(v34Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        w44 w44Var = this.G;
        String[] strArr = w44Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        yw6.d0(w44Var.d1).c2(true, str, str2, new ov0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // ie9
    public final int b() {
        if (this.d != 0) {
            return this.f.size() + 4;
        }
        ArrayList arrayList = this.h;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.s;
        ArrayList arrayList3 = this.r;
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.E) {
            return this.G.getRecentEmoji().size() + 1;
        }
        int i = 2;
        if (arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
            return 2;
        }
        if (!arrayList2.isEmpty()) {
            i = 3;
        } else if (arrayList.isEmpty()) {
            i = 1;
        }
        int size = arrayList.size() + i;
        if (arrayList3.isEmpty()) {
            return size;
        }
        return arrayList3.size() + size + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
    
        if (r7 == 2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x004f, code lost:
    
        if (r7 == 1) goto L44;
     */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2 = 2;
        if (this.d != 0) {
            if (i != 0) {
                if (i == 1) {
                    return 4;
                }
                if (i != 2) {
                    return i == b() - 1 ? 5 : 0;
                }
                return 3;
            }
            return 1;
        }
        if (i != 0) {
            ArrayList arrayList = this.s;
            ArrayList arrayList2 = this.r;
            ArrayList arrayList3 = this.h;
            if (i == 1 && this.E && arrayList3.isEmpty() && arrayList2.isEmpty() && arrayList.isEmpty()) {
                return 2;
            }
            if (arrayList.isEmpty()) {
                if (!arrayList3.isEmpty()) {
                }
                if (arrayList2.isEmpty()) {
                    return 0;
                }
                if (!arrayList.isEmpty()) {
                    i2 = 3;
                } else if (arrayList3.isEmpty()) {
                    i2 = 1;
                }
                if (i != arrayList3.size() + i2) {
                    return 0;
                }
            } else if (i == 1) {
                return 4;
            }
            return 3;
        }
        return 1;
    }

    @Override // ie9
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            kbb kbbVar = (kbb) view;
            if (this.d != 0) {
                kbbVar.a(0, fg6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                kbbVar.a(0, fg6.M0(2131744474, null));
                return;
            } else {
                kbbVar.a(0, fg6.M0(2131744473, null));
                return;
            }
        }
        f44 f44Var = (f44) view;
        f44Var.a = i;
        f44Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        if (this.d != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.E) {
                str = this.G.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((uw6) arrayList2.get(i4)).a : ((uw6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
                str2 = str;
                z = false;
            }
            document = null;
        }
        if (str != null && str.startsWith("animated_")) {
            try {
                l = Long.valueOf(Long.parseLong(str.substring(9)));
                str4 = null;
                str3 = null;
            } catch (Exception unused) {
            }
            if (document == null || l != null) {
                f44Var.setPadding(ul.M(3.0f), ul.M(3.0f), ul.M(3.0f), ul.M(3.0f));
            } else {
                f44Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                f44Var.a(null, z);
                if (f44Var.getSpan() == null || f44Var.getSpan().document != document) {
                    f44Var.setSpan(new um(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                f44Var.a(null, z);
                if (f44Var.getSpan() == null || f44Var.getSpan().getDocumentId() != l.longValue()) {
                    f44Var.setSpan(new um(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                f44Var.a(yx3.f(str3), z);
                f44Var.setSpan(null);
            } else {
                f44Var.a(null, z);
                f44Var.setSpan(null);
            }
            f44Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        f44Var.setPadding(ul.M(3.0f), ul.M(3.0f), ul.M(3.0f), ul.M(3.0f));
        if (document == null) {
        }
        f44Var.setTag(str4);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        w44 w44Var = this.G;
        nvb nvbVar = w44Var.a2;
        if (i == 0) {
            view = new f44(w44Var.getContext());
        } else if (i == 1) {
            View view2 = new View(w44Var.getContext());
            view2.setLayoutParams(new qe9(-1, w44Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new kbb(w44Var.getContext(), true, false, w44Var.a2, w44Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams qe9Var = new qe9(-1, ul.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(qe9Var);
            view = view3;
        } else if (i != 5) {
            ld ldVar = new ld((byte) 18, w44Var.getContext(), this);
            TextView textView = new TextView(w44Var.getContext());
            xg4.u(16.0f, 2131747892, 1, textView, null);
            int i2 = svb.Df;
            qwb.X(textView, i2, nvbVar);
            ldVar.addView(textView, n0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(w44Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
            ldVar.addView(imageView, n0f.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            ldVar.setLayoutParams(new qe9(-1, -2));
            view = ldVar;
        } else {
            View view4 = new View(w44Var.getContext());
            view4.setLayoutParams(new qe9(-1, ul.M(68.0f)));
            view = view4;
        }
        return new md9(view);
    }
}
