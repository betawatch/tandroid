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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x24 extends sb9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ x34 G;
    public final s24 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public w24 y;

    public x24(x34 x34Var, Context context) {
        this.G = x34Var;
        s24 s24Var = new s24(context, x34Var.d1, new o92(this, (byte) 25), new pv3(this, (byte) 4), x34Var.a2);
        this.c = s24Var;
        s24Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), gl.M(5.0f));
        s24Var.setClipToPadding(false);
        s24Var.g3.r = false;
        s24Var.setNestedScrollingEnabled(false);
        s24Var.setDrawSelection(false);
        s24Var.setOnTouchListener(new t24(this, (byte) 0));
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        x34 x34Var = this.G;
        k24 k24Var = x34Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            bc9 adapter = k24Var.getAdapter();
            h24 h24Var = x34Var.S;
            if (adapter != h24Var) {
                k24Var.setAdapter(h24Var);
                this.E = false;
            }
            this.d = 0L;
            x34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        w24 w24Var = this.y;
        if (w24Var != null) {
            gl.r(w24Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        x34Var.W.d(true);
        w24 w24Var2 = new w24(this);
        this.y = w24Var2;
        gl.e3(w24Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        x34 x34Var = this.G;
        String[] strArr = x34Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        ov6.d0(x34Var.d1).c2(true, str, str2, new wu0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // bc9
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
    @Override // bc9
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

    @Override // bc9
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            u8b u8bVar = (u8b) view;
            if (this.d != 0) {
                u8bVar.a(0, ve6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                u8bVar.a(0, ve6.M0(2131744524, null));
                return;
            } else {
                u8bVar.a(0, ve6.M0(2131744523, null));
                return;
            }
        }
        g34 g34Var = (g34) view;
        g34Var.a = i;
        g34Var.e = null;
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
                str = i4 < arrayList2.size() ? ((kv6) arrayList2.get(i4)).a : ((kv6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                g34Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
            } else {
                g34Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                g34Var.a(null, z);
                if (g34Var.getSpan() == null || g34Var.getSpan().document != document) {
                    g34Var.setSpan(new gm(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                g34Var.a(null, z);
                if (g34Var.getSpan() == null || g34Var.getSpan().getDocumentId() != l.longValue()) {
                    g34Var.setSpan(new gm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                g34Var.a(zw3.f(str3), z);
                g34Var.setSpan(null);
            } else {
                g34Var.a(null, z);
                g34Var.setSpan(null);
            }
            g34Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        g34Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        if (document == null) {
        }
        g34Var.setTag(str4);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        x34 x34Var = this.G;
        ysb ysbVar = x34Var.a2;
        if (i == 0) {
            view = new g34(x34Var.getContext());
        } else if (i == 1) {
            View view2 = new View(x34Var.getContext());
            view2.setLayoutParams(new kc9(-1, x34Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new u8b(x34Var.getContext(), true, false, x34Var.a2, x34Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams kc9Var = new kc9(-1, gl.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(kc9Var);
            view = view3;
        } else if (i != 5) {
            yc ycVar = new yc((byte) 18, x34Var.getContext(), this);
            TextView textView = new TextView(x34Var.getContext());
            of4.v(16.0f, 2131747936, 1, textView, null);
            int i2 = ctb.Df;
            aub.X(textView, i2, ysbVar);
            ycVar.addView(textView, uxe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(x34Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            aub.s(imageView, i2, ysbVar, PorterDuff.Mode.MULTIPLY);
            ycVar.addView(imageView, uxe.e(48, 48, 85));
            imageView.setOnClickListener(new g6(this, (byte) 5));
            ycVar.setLayoutParams(new kc9(-1, -2));
            view = ycVar;
        } else {
            View view4 = new View(x34Var.getContext());
            view4.setLayoutParams(new kc9(-1, gl.M(68.0f)));
            view = view4;
        }
        return new db9(view);
    }
}
