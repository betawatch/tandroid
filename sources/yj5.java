// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yj5 extends fg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public uj5 f;
    public String h;
    public int n;
    public final /* synthetic */ zj5 r;

    public yj5(zj5 zj5Var, Context context) {
        this.r = zj5Var;
        this.c = context;
        C(true);
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return d(hh9Var.b()) == 0;
    }

    public final void E(String str) {
        zj5 zj5Var = this.r;
        if (zj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            gg9 gg9Var = zj5Var.d;
            if (isEmpty) {
                gg9Var.setBackground(null);
            } else {
                izb.h(gyb.X5, zj5Var.getResourceProvider(), gg9Var);
            }
        }
        if (this.n != 0) {
            zj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        uj5 uj5Var = this.f;
        if (uj5Var != null) {
            bm.r(uj5Var);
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
        zcb zcbVar = zj5Var.b;
        if (isEmpty2) {
            zcbVar.setVisibility(8);
            zj5Var.b.e(false, true);
            return;
        }
        int visibility = zcbVar.getVisibility();
        zcb zcbVar2 = zj5Var.b;
        if (visibility != 0) {
            zcbVar2.setVisibility(0);
            zj5Var.b.e(true, false);
        } else {
            zcbVar2.e(true, true);
        }
        uj5 uj5Var2 = new uj5(this, str, (byte) 2);
        this.f = uj5Var2;
        bm.g3(uj5Var2, 300L);
    }

    @Override // lg9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // lg9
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

    @Override // lg9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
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
        qdb qdbVar = (qdb) hh9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        qdbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        zj5 zj5Var = this.r;
        cyb resourceProvider = zj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fs4(gyb.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            qdbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new fs4(gyb.k6, resourceProvider), length, lowerCase.length() + length, 0);
            qdbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zj5Var.r;
        qdbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : zj5Var.e0(zj5Var.w) != null ? zj5Var.e0(zj5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        qdb qdbVar;
        if (i != 0) {
            int i2 = gyb.v6;
            zj5 zj5Var = this.r;
            yl5 yl5Var = new yl5(this.c, i2, 21, 0, 0, false, false, zj5Var.getResourceProvider());
            yl5Var.setText(ki6.M0(zj5Var.O ? 2131752078 : 2131752077, null));
            qdbVar = yl5Var;
        } else {
            qdb qdbVar2 = new qdb(this.c, 3);
            izb.h(gyb.X5, null, qdbVar2);
            qdbVar = qdbVar2;
        }
        qdbVar.setLayoutParams(new tg9(-1, -2));
        return new qf9(qdbVar);
    }
}
