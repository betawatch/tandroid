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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class w24 extends tb9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ w34 G;
    public final r24 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public v24 y;

    public w24(w34 w34Var, Context context) {
        this.G = w34Var;
        r24 r24Var = new r24(context, w34Var.d1, new o92(this, (byte) 25), new ov3(this, (byte) 4), w34Var.a2);
        this.c = r24Var;
        r24Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), gl.M(5.0f));
        r24Var.setClipToPadding(false);
        r24Var.g3.r = false;
        r24Var.setNestedScrollingEnabled(false);
        r24Var.setDrawSelection(false);
        r24Var.setOnTouchListener(new s24(this, (byte) 0));
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        w34 w34Var = this.G;
        j24 j24Var = w34Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            cc9 adapter = j24Var.getAdapter();
            g24 g24Var = w34Var.S;
            if (adapter != g24Var) {
                j24Var.setAdapter(g24Var);
                this.E = false;
            }
            this.d = 0L;
            w34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        v24 v24Var = this.y;
        if (v24Var != null) {
            gl.r(v24Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        w34Var.W.d(true);
        v24 v24Var2 = new v24(this);
        this.y = v24Var2;
        gl.e3(v24Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        w34 w34Var = this.G;
        String[] strArr = w34Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        nv6.d0(w34Var.d1).c2(true, str, str2, new wu0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // cc9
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
    @Override // cc9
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

    @Override // cc9
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            v8b v8bVar = (v8b) view;
            if (this.d != 0) {
                v8bVar.a(0, ue6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                v8bVar.a(0, ue6.M0(2131744519, null));
                return;
            } else {
                v8bVar.a(0, ue6.M0(2131744518, null));
                return;
            }
        }
        f34 f34Var = (f34) view;
        f34Var.a = i;
        f34Var.e = null;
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
                str = i4 < arrayList2.size() ? ((jv6) arrayList2.get(i4)).a : ((jv6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                f34Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
            } else {
                f34Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                f34Var.a(null, z);
                if (f34Var.getSpan() == null || f34Var.getSpan().document != document) {
                    f34Var.setSpan(new gm(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                f34Var.a(null, z);
                if (f34Var.getSpan() == null || f34Var.getSpan().getDocumentId() != l.longValue()) {
                    f34Var.setSpan(new gm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                f34Var.a(yw3.f(str3), z);
                f34Var.setSpan(null);
            } else {
                f34Var.a(null, z);
                f34Var.setSpan(null);
            }
            f34Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        f34Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        if (document == null) {
        }
        f34Var.setTag(str4);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        w34 w34Var = this.G;
        atb atbVar = w34Var.a2;
        if (i == 0) {
            view = new f34(w34Var.getContext());
        } else if (i == 1) {
            View view2 = new View(w34Var.getContext());
            view2.setLayoutParams(new lc9(-1, w34Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new v8b(w34Var.getContext(), true, false, w34Var.a2, w34Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams lc9Var = new lc9(-1, gl.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(lc9Var);
            view = view3;
        } else if (i != 5) {
            yc ycVar = new yc((byte) 18, w34Var.getContext(), this);
            TextView textView = new TextView(w34Var.getContext());
            nf4.v(16.0f, 2131747931, 1, textView, null);
            int i2 = etb.Df;
            cub.X(textView, i2, atbVar);
            ycVar.addView(textView, vxe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(w34Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            cub.s(imageView, i2, atbVar, PorterDuff.Mode.MULTIPLY);
            ycVar.addView(imageView, vxe.e(48, 48, 85));
            imageView.setOnClickListener(new g6(this, (byte) 5));
            ycVar.setLayoutParams(new lc9(-1, -2));
            view = ycVar;
        } else {
            View view4 = new View(w34Var.getContext());
            view4.setLayoutParams(new lc9(-1, gl.M(68.0f)));
            view = view4;
        }
        return new eb9(view);
    }
}
