// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wj5 extends dg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public sj5 f;
    public String h;
    public int n;
    public final /* synthetic */ xj5 r;

    public wj5(xj5 xj5Var, Context context) {
        this.r = xj5Var;
        this.c = context;
        C(true);
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return d(fh9Var.b()) == 0;
    }

    public final void E(String str) {
        xj5 xj5Var = this.r;
        if (xj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            eg9 eg9Var = xj5Var.d;
            if (isEmpty) {
                eg9Var.setBackground(null);
            } else {
                gzb.h(eyb.X5, xj5Var.getResourceProvider(), eg9Var);
            }
        }
        if (this.n != 0) {
            xj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        sj5 sj5Var = this.f;
        if (sj5Var != null) {
            bm.r(sj5Var);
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
        xcb xcbVar = xj5Var.b;
        if (isEmpty2) {
            xcbVar.setVisibility(8);
            xj5Var.b.e(false, true);
            return;
        }
        int visibility = xcbVar.getVisibility();
        xcb xcbVar2 = xj5Var.b;
        if (visibility != 0) {
            xcbVar2.setVisibility(0);
            xj5Var.b.e(true, false);
        } else {
            xcbVar2.e(true, true);
        }
        sj5 sj5Var2 = new sj5(this, str, (byte) 2);
        this.f = sj5Var2;
        bm.g3(sj5Var2, 300L);
    }

    @Override // jg9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // jg9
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

    @Override // jg9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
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
        odb odbVar = (odb) fh9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        odbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        xj5 xj5Var = this.r;
        ayb resourceProvider = xj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fs4(eyb.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            odbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new fs4(eyb.k6, resourceProvider), length, lowerCase.length() + length, 0);
            odbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = xj5Var.r;
        odbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : xj5Var.e0(xj5Var.w) != null ? xj5Var.e0(xj5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        odb odbVar;
        if (i != 0) {
            int i2 = eyb.v6;
            xj5 xj5Var = this.r;
            wl5 wl5Var = new wl5(this.c, i2, 21, 0, 0, false, false, xj5Var.getResourceProvider());
            wl5Var.setText(ii6.M0(xj5Var.O ? 2131752078 : 2131752077, null));
            odbVar = wl5Var;
        } else {
            odb odbVar2 = new odb(this.c, 3);
            gzb.h(eyb.X5, null, odbVar2);
            odbVar = odbVar2;
        }
        odbVar.setLayoutParams(new rg9(-1, -2));
        return new of9(odbVar);
    }
}
