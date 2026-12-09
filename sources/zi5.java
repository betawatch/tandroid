// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zi5 extends gf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ui5 f;
    public String h;
    public int n;
    public final /* synthetic */ aj5 r;

    public zi5(aj5 aj5Var, Context context) {
        this.r = aj5Var;
        this.c = context;
        C(true);
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return d(ig9Var.b()) == 0;
    }

    public final void E(String str) {
        aj5 aj5Var = this.r;
        if (aj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            hf9 hf9Var = aj5Var.d;
            if (isEmpty) {
                hf9Var.setBackground(null);
            } else {
                lxb.h(nwb.d6, aj5Var.getResourceProvider(), hf9Var);
            }
        }
        if (this.n != 0) {
            aj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ui5 ui5Var = this.f;
        if (ui5Var != null) {
            bm.r(ui5Var);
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
        kbb kbbVar = aj5Var.b;
        if (isEmpty2) {
            kbbVar.setVisibility(8);
            aj5Var.b.e(false, true);
            return;
        }
        int visibility = kbbVar.getVisibility();
        kbb kbbVar2 = aj5Var.b;
        if (visibility != 0) {
            kbbVar2.setVisibility(0);
            aj5Var.b.e(true, false);
        } else {
            kbbVar2.e(true, true);
        }
        ui5 ui5Var2 = new ui5(this, str, (byte) 3);
        this.f = ui5Var2;
        bm.g3(ui5Var2, 300L);
    }

    @Override // mf9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // mf9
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

    @Override // mf9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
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
        bcb bcbVar = (bcb) ig9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        bcbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        aj5 aj5Var = this.r;
        iwb resourceProvider = aj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new rr4(nwb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            bcbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new rr4(nwb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            bcbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = aj5Var.r;
        bcbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : aj5Var.d0(aj5Var.w) != null ? aj5Var.d0(aj5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        bcb bcbVar;
        if (i != 0) {
            int i2 = nwb.B6;
            aj5 aj5Var = this.r;
            zk5 zk5Var = new zk5(this.c, i2, 21, 0, 0, false, false, aj5Var.getResourceProvider());
            zk5Var.setText(kh6.M0(aj5Var.O ? 2131752077 : 2131752076, null));
            bcbVar = zk5Var;
        } else {
            bcb bcbVar2 = new bcb(this.c, 3);
            lxb.h(nwb.d6, null, bcbVar2);
            bcbVar = bcbVar2;
        }
        bcbVar.setLayoutParams(new uf9(-1, -2));
        return new re9(bcbVar);
    }
}
