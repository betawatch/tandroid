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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y34 extends xe9 {
    public boolean E;
    public boolean F;
    public final /* synthetic */ y44 G;
    public final t34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public x34 y;

    public y34(y44 y44Var, Context context) {
        this.G = y44Var;
        t34 t34Var = new t34(context, y44Var.d1, new ia2(this, (byte) 25), new lw3(this, (byte) 5), y44Var.a2);
        this.c = t34Var;
        t34Var.setPadding(am.M(10.0f), 0, am.M(10.0f), am.M(5.0f));
        t34Var.setClipToPadding(false);
        t34Var.h3.r = false;
        t34Var.setNestedScrollingEnabled(false);
        t34Var.setDrawSelection(false);
        t34Var.setOnTouchListener(new u34(this, (byte) 0));
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        y44 y44Var = this.G;
        l34 l34Var = y44Var.Q;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            df9 adapter = l34Var.getAdapter();
            i34 i34Var = y44Var.S;
            if (adapter != i34Var) {
                l34Var.setAdapter(i34Var);
                this.E = false;
            }
            this.d = 0L;
            y44Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        x34 x34Var = this.y;
        if (x34Var != null) {
            am.r(x34Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.F = false;
        y44Var.W.d(true);
        x34 x34Var2 = new x34(this);
        this.y = x34Var2;
        am.g3(x34Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        y44 y44Var = this.G;
        String[] strArr = y44Var.X0;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        rx6.d0(y44Var.d1).c2(true, str, str2, new tv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // df9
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
    @Override // df9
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

    @Override // df9
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            bcb bcbVar = (bcb) view;
            if (this.d != 0) {
                bcbVar.a(0, jh6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                bcbVar.a(0, jh6.M0(2131744451, null));
                return;
            } else {
                bcbVar.a(0, jh6.M0(2131744450, null));
                return;
            }
        }
        h44 h44Var = (h44) view;
        h44Var.a = i;
        h44Var.e = null;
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
                str = i4 < arrayList2.size() ? ((nx6) arrayList2.get(i4)).a : ((nx6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                h44Var.setPadding(am.M(3.0f), am.M(3.0f), am.M(3.0f), am.M(3.0f));
            } else {
                h44Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                h44Var.a(null, z);
                if (h44Var.getSpan() == null || h44Var.getSpan().document != document) {
                    h44Var.setSpan(new an(document, (Paint.FontMetricsInt) null));
                }
            } else if (l != null) {
                h44Var.a(null, z);
                if (h44Var.getSpan() == null || h44Var.getSpan().getDocumentId() != l.longValue()) {
                    h44Var.setSpan(new an(l.longValue(), (Paint.FontMetricsInt) null));
                }
            } else if (str3 != null) {
                h44Var.a(ay3.f(str3), z);
                h44Var.setSpan(null);
            } else {
                h44Var.a(null, z);
                h44Var.setSpan(null);
            }
            h44Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        h44Var.setPadding(am.M(3.0f), am.M(3.0f), am.M(3.0f), am.M(3.0f));
        if (document == null) {
        }
        h44Var.setTag(str4);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        y44 y44Var = this.G;
        ewb ewbVar = y44Var.a2;
        if (i == 0) {
            view = new h44(y44Var.getContext());
        } else if (i == 1) {
            View view2 = new View(y44Var.getContext());
            view2.setLayoutParams(new lf9(-1, y44Var.c1));
            view = view2;
        } else if (i == 3) {
            view = new bcb(y44Var.getContext(), true, false, y44Var.a2, y44Var.j2);
        } else if (i == 4) {
            ViewGroup.LayoutParams lf9Var = new lf9(-1, am.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(lf9Var);
            view = view3;
        } else if (i != 5) {
            jd jdVar = new jd((byte) 18, y44Var.getContext(), this);
            TextView textView = new TextView(y44Var.getContext());
            ah4.u(16.0f, 2131747875, 1, textView, null);
            int i2 = jwb.Df;
            hxb.X(textView, i2, ewbVar);
            jdVar.addView(textView, b1f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(y44Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
            jdVar.addView(imageView, b1f.e(48, 48, 85));
            imageView.setOnClickListener(new h6(this, (byte) 5));
            jdVar.setLayoutParams(new lf9(-1, -2));
            view = jdVar;
        } else {
            View view4 = new View(y44Var.getContext());
            view4.setLayoutParams(new lf9(-1, am.M(68.0f)));
            view = view4;
        }
        return new ie9(view);
    }
}
