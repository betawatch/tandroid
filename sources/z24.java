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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z24 extends qb9 {
    public boolean H;
    public boolean I;
    public final /* synthetic */ w34 J;
    public final v24 c;
    public long d;
    public rzc e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public y24 y;

    public z24(w34 w34Var, Context context) {
        this.J = w34Var;
        v24 v24Var = new v24(context, w34Var.g1, new z82(this, (byte) 25), new et3(this, (byte) 6), w34Var.d2);
        this.c = v24Var;
        v24Var.setPadding(pm.M(10.0f), 0, pm.M(10.0f), pm.M(5.0f));
        v24Var.setClipToPadding(false);
        v24Var.j3.r = false;
        v24Var.setNestedScrollingEnabled(false);
        v24Var.setDrawSelection(false);
        v24Var.setOnTouchListener(new w24(this, (byte) 0));
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 0 || i == 4;
    }

    public final void E(String str, boolean z) {
        w34 w34Var = this.J;
        n24 n24Var = w34Var.T;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            vb9 adapter = n24Var.getAdapter();
            l24 l24Var = w34Var.V;
            if (adapter != l24Var) {
                n24Var.setAdapter(l24Var);
                this.H = false;
            }
            this.d = 0L;
            w34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        y24 y24Var = this.y;
        if (y24Var != null) {
            pm.r(y24Var);
        }
        if (TextUtils.isEmpty(this.w)) {
            return;
        }
        this.n.clear();
        this.I = false;
        w34Var.c0.d(true);
        y24 y24Var2 = new y24(this);
        this.y = y24Var2;
        pm.i3(y24Var2, z ? 300L : 0L);
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        w34 w34Var = this.J;
        String[] strArr = w34Var.a1;
        String str = (strArr == null || strArr.length == 0) ? "" : strArr[0];
        String str2 = this.w;
        if (str2 == null) {
            return;
        }
        cw6.e0(w34Var.g1).d2(true, str, str2, new qv0((Object) this, str2, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override // vb9
    public final int b() {
        if (this.d != 0) {
            return this.f.size() + 4;
        }
        ArrayList arrayList = this.h;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.s;
        ArrayList arrayList3 = this.r;
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.H) {
            return this.J.getRecentEmoji().size() + 1;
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
    @Override // vb9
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
            if (i == 1 && this.H && arrayList3.isEmpty() && arrayList2.isEmpty() && arrayList.isEmpty()) {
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

    @Override // vb9
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        String str;
        String str2;
        TLRPC.Document document;
        String str3;
        String str4;
        Long l;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        ArrayList arrayList = this.s;
        boolean z = true;
        int i3 = 1;
        ArrayList arrayList2 = this.h;
        if (i2 != 0) {
            if (i2 != 3) {
                return;
            }
            n6b n6bVar = (n6b) view;
            if (this.d != 0) {
                n6bVar.a(0, rf6.G(this.f.size(), "EmojiCount", new Object[0]));
                return;
            }
            if (!arrayList.isEmpty()) {
                i3 = 3;
            } else if (!arrayList2.isEmpty()) {
                i3 = 2;
            }
            if (i == arrayList2.size() + i3) {
                n6bVar.a(0, rf6.M0(2131744293, null));
                return;
            } else {
                n6bVar.a(0, rf6.M0(2131744292, null));
                return;
            }
        }
        h34 h34Var = (h34) view;
        h34Var.a = i;
        h34Var.e = null;
        int i4 = i - 1;
        if (!arrayList.isEmpty() || this.d != 0) {
            i4 = i - 3;
        } else if (!arrayList2.isEmpty()) {
            i4 = i - 2;
        }
        long j = this.d;
        w34 w34Var = this.J;
        if (j != 0) {
            document = (TLRPC.Document) this.f.get(i4);
            z = false;
            str = null;
            str2 = null;
        } else {
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList3 = this.r;
            if (isEmpty && arrayList3.isEmpty() && !this.H) {
                str = w34Var.getRecentEmoji().get(i4);
                str2 = str;
            } else {
                str = i4 < arrayList2.size() ? ((yv6) arrayList2.get(i4)).a : ((yv6) arrayList3.get((i4 - arrayList2.size()) - 1)).a;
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
                h34Var.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
            } else {
                h34Var.setPadding(0, 0, 0, 0);
            }
            if (document == null) {
                h34Var.a(null, z);
                if (h34Var.getSpan() == null || h34Var.getSpan().document != document) {
                    h34Var.b(new pn(document, (Paint.FontMetricsInt) null), w34Var.c);
                }
            } else if (l != null) {
                h34Var.a(null, z);
                if (h34Var.getSpan() == null || h34Var.getSpan().getDocumentId() != l.longValue()) {
                    h34Var.b(new pn(l.longValue(), (Paint.FontMetricsInt) null), w34Var.c);
                }
            } else if (str3 != null) {
                h34Var.a(wx3.f(str3), z);
                h34Var.b(null, w34Var.c);
            } else {
                h34Var.a(null, z);
                h34Var.b(null, w34Var.c);
            }
            h34Var.setTag(str4);
        }
        str3 = str2;
        str4 = str;
        l = null;
        if (document == null) {
        }
        h34Var.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
        if (document == null) {
        }
        h34Var.setTag(str4);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        w34 w34Var = this.J;
        wue wueVar = w34Var.d2;
        if (i == 0) {
            view = new h34(w34Var.getContext());
        } else if (i == 1) {
            View view2 = new View(w34Var.getContext());
            view2.setLayoutParams(new dc9(-1, w34Var.f1));
            view = view2;
        } else if (i == 3) {
            view = new n6b(w34Var.getContext(), true, false, w34Var.d2, w34Var.l2);
        } else if (i == 4) {
            ViewGroup.LayoutParams dc9Var = new dc9(-1, pm.M(79.0f));
            View view3 = this.c;
            view3.setLayoutParams(dc9Var);
            view = view3;
        } else if (i != 5) {
            ke keVar = new ke((byte) 19, w34Var.getContext(), this);
            TextView textView = new TextView(w34Var.getContext());
            of4.v(16.0f, 2131747749, 1, textView, null);
            int i2 = ave.xf;
            bwe.X(textView, i2, wueVar);
            keVar.addView(textView, g2i.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
            ImageView imageView = new ImageView(w34Var.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.msg_emoji_question);
            bwe.s(imageView, i2, wueVar, PorterDuff.Mode.MULTIPLY);
            keVar.addView(imageView, g2i.e(48, 48, 85));
            imageView.setOnClickListener(new i6(this, (byte) 5));
            keVar.setLayoutParams(new dc9(-1, -2));
            view = keVar;
        } else {
            View view4 = new View(w34Var.getContext());
            view4.setLayoutParams(new dc9(-1, pm.M(68.0f)));
            view = view4;
        }
        return new bb9(view);
    }
}
