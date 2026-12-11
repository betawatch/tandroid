// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yi5 extends xe9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ti5 f;
    public String h;
    public int n;
    public final /* synthetic */ zi5 r;

    public yi5(zi5 zi5Var, Context context) {
        this.r = zi5Var;
        this.c = context;
        C(true);
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return d(zf9Var.b()) == 0;
    }

    public final void E(String str) {
        zi5 zi5Var = this.r;
        if (zi5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ye9 ye9Var = zi5Var.d;
            if (isEmpty) {
                ye9Var.setBackground(null);
            } else {
                hxb.h(jwb.d6, zi5Var.getResourceProvider(), ye9Var);
            }
        }
        if (this.n != 0) {
            zi5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ti5 ti5Var = this.f;
        if (ti5Var != null) {
            am.r(ti5Var);
            this.f = null;
        }
        this.h = null;
        int b = b();
        if (b > 0) {
            this.d.clear();
            this.e.clear();
            q(0, b);
        }
        boolean isEmpty2 = TextUtils.isEmpty(str);
        gbb gbbVar = zi5Var.b;
        if (isEmpty2) {
            gbbVar.setVisibility(8);
            zi5Var.b.e(false, true);
            return;
        }
        int visibility = gbbVar.getVisibility();
        gbb gbbVar2 = zi5Var.b;
        if (visibility != 0) {
            gbbVar2.setVisibility(0);
            zi5Var.b.e(true, false);
        } else {
            gbbVar2.e(true, true);
        }
        ti5 ti5Var2 = new ti5(this, str, (byte) 3);
        this.f = ti5Var2;
        am.g3(ti5Var2, 300L);
    }

    @Override // df9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // df9
    public final long c(int i) {
        if (d(i) != 0) {
            return -1L;
        }
        ArrayList arrayList = i > this.d.size() ? this.e : this.d;
        if (i > this.d.size()) {
            i = (i - this.d.size()) - 1;
        }
        return ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.id;
    }

    @Override // df9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        ArrayList arrayList;
        if (d(i) != 0) {
            return;
        }
        boolean z = i > this.d.size();
        if (z) {
            arrayList = this.e;
            i = (i - this.d.size()) - 1;
        } else {
            arrayList = this.d;
        }
        xbb xbbVar = (xbb) zf9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        xbbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        zi5 zi5Var = this.r;
        ewb resourceProvider = zi5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new pr4(jwb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            xbbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new pr4(jwb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            xbbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zi5Var.r;
        xbbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : zi5Var.e0(zi5Var.w) != null ? zi5Var.e0(zi5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        xbb xbbVar;
        if (i != 0) {
            int i2 = jwb.B6;
            zi5 zi5Var = this.r;
            yk5 yk5Var = new yk5(this.c, i2, 21, 0, 0, false, false, zi5Var.getResourceProvider());
            yk5Var.setText(jh6.M0(zi5Var.O ? 2131752078 : 2131752077, null));
            xbbVar = yk5Var;
        } else {
            xbb xbbVar2 = new xbb(this.c, 3);
            hxb.h(jwb.d6, null, xbbVar2);
            xbbVar = xbbVar2;
        }
        xbbVar.setLayoutParams(new lf9(-1, -2));
        return new ie9(xbbVar);
    }
}
