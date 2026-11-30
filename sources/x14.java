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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x14 extends k99 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ x24 G;
    public final s14 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public w14 y;

    public x14(x24 x24Var, Context context) {
        this.G = x24Var;
        s14 s14Var = new s14(context, x24Var.d1, new t82(this, (byte) 25), new ou3(this, (byte) 4), x24Var.a2);
        this.c = s14Var;
        s14Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), gl.M(5.0f));
        s14Var.setClipToPadding(false);
        s14Var.g3.r = false;
        s14Var.setNestedScrollingEnabled(false);
        s14Var.setDrawSelection(false);
        s14Var.setOnTouchListener(new t14(this, (byte) 0));
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        x24 x24Var = this.G;
        k14 k14Var = x24Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            r99 adapter = k14Var.getAdapter();
            h14 h14Var = x24Var.S;
            if (adapter != h14Var) {
                k14Var.setAdapter(h14Var);
                this.E = false;
            }
            this.d = 0L;
            x24Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        w14 w14Var = this.y;
        if (w14Var != null) {
            gl.r(w14Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        x24Var.W.d(true);
        w14 w14Var2 = new w14(this);
        this.y = w14Var2;
        gl.e3(w14Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        x24 x24Var = this.G;
        String[] strArr = x24Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        ot6.d0(x24Var.d1).c2(true, str, str2, new ku0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // r99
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
    @Override // r99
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

    @Override // r99
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = na9Var.f;
        View view = na9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            j6b j6bVar = (j6b) view;
            if (this.d != 0) {
                j6bVar.a(0, sc6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                j6bVar.a(0, sc6.M0(2131744524, null));
                return;
            } else {
                j6bVar.a(0, sc6.M0(2131744523, null));
                return;
            }
        }
        g24 g24Var = (g24) view;
        g24Var.a = i;
        g24Var.e = null;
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
                str = i4 < arrayList2.size() ? ((kt6) arrayList2.get(i4)).a : ((kt6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                g24Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
            } else {
                g24Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                g24Var.a(null, z);
                if (g24Var.getSpan() == null || g24Var.getSpan().document != document) {
                    g24Var.setSpan(new gm(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                g24Var.a(null, z);
                if (g24Var.getSpan() == null || g24Var.getSpan().getDocumentId() != l.longValue()) {
                    g24Var.setSpan(new gm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                g24Var.a(yv3.f(str3), z);
                g24Var.setSpan(null);
            } else {
                g24Var.a(null, z);
                g24Var.setSpan(null);
            }
            g24Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        g24Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        if (document == null) {
        }
        g24Var.setTag(str4);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        x24 x24Var = this.G;
        kqb kqbVar = x24Var.a2;
        if (i == 0) {
            view = new g24(x24Var.getContext());
        } else if (i == 1) {
            View view2 = new View(x24Var.getContext());
            view2.setLayoutParams(new z99(-1, x24Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new j6b(x24Var.getContext(), true, false, x24Var.a2, x24Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams z99Var = new z99(-1, gl.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(z99Var);
            view = view3;
        } else if (i != 5) {
            yc ycVar = new yc((byte) 18, x24Var.getContext(), this);
            TextView textView = new TextView(x24Var.getContext());
            me4.u(16.0f, 2131747936, 1, textView, null);
            int i2 = pqb.Df;
            nrb.X(textView, i2, kqbVar);
            ycVar.addView(textView, que.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(x24Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
            ycVar.addView(imageView, que.e(48, 48, 85));
            imageView.setOnClickListener(new g6(this, (byte) 5));
            ycVar.setLayoutParams(new z99(-1, -2));
            view = ycVar;
        } else {
            View view4 = new View(x24Var.getContext());
            view4.setLayoutParams(new z99(-1, gl.M(68.0f)));
            view = view4;
        }
        return new v89(view);
    }
}
