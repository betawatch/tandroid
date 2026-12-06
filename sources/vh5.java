// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vh5 extends be9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public uh5 f;
    public String h;
    public int n;
    public final /* synthetic */ wh5 r;

    public vh5(wh5 wh5Var, Context context) {
        this.r = wh5Var;
        this.c = context;
        C(true);
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return d(ef9Var.b()) == 0;
    }

    public final void E(String str) {
        wh5 wh5Var = this.r;
        if (wh5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ce9 ce9Var = wh5Var.d;
            if (isEmpty) {
                ce9Var.setBackground(null);
            } else {
                qwb.h(svb.d6, wh5Var.getResourceProvider(), ce9Var);
            }
        }
        if (this.n != 0) {
            wh5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        uh5 uh5Var = this.f;
        if (uh5Var != null) {
            ul.r(uh5Var);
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
        pab pabVar = wh5Var.b;
        if (isEmpty2) {
            pabVar.setVisibility(8);
            wh5Var.b.e(false, true);
            return;
        }
        int visibility = pabVar.getVisibility();
        pab pabVar2 = wh5Var.b;
        if (visibility != 0) {
            pabVar2.setVisibility(0);
            wh5Var.b.e(true, false);
        } else {
            pabVar2.e(true, true);
        }
        uh5 uh5Var2 = new uh5(this, str, (byte) 0);
        this.f = uh5Var2;
        ul.f3(uh5Var2, 300L);
    }

    @Override // ie9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // ie9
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

    @Override // ie9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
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
        gbb gbbVar = (gbb) ef9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        gbbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        wh5 wh5Var = this.r;
        nvb resourceProvider = wh5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new lr4(svb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            gbbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new lr4(svb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            gbbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = wh5Var.r;
        gbbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : wh5Var.d0(wh5Var.w) != null ? wh5Var.d0(wh5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        gbb gbbVar;
        if (i != 0) {
            int i2 = svb.B6;
            wh5 wh5Var = this.r;
            vj5 vj5Var = new vj5(this.c, i2, 21, 0, 0, false, false, wh5Var.getResourceProvider());
            vj5Var.setText(fg6.M0(wh5Var.O ? 2131752077 : 2131752076, null));
            gbbVar = vj5Var;
        } else {
            gbb gbbVar2 = new gbb(this.c, 3);
            qwb.h(svb.d6, null, gbbVar2);
            gbbVar = gbbVar2;
        }
        gbbVar.setLayoutParams(new qe9(-1, -2));
        return new md9(gbbVar);
    }
}
