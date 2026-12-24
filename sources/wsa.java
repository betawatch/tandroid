// default package

import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wsa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wsa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                e eVar = ((xsa) obj).f.h1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).o();
                    break;
                }
                break;
            case 1:
                ((jha) obj).run();
                break;
            case 2:
                oua ouaVar = (oua) obj;
                if (ouaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    mua muaVar = ouaVar.d;
                    int i2 = ouaVar.c[intValue];
                    fc7 fc7Var = ouaVar.b[intValue];
                    vk4 vk4Var = ((tk4) ((d65) muaVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = vk4.t0;
                    vk4Var.e(i2, ouaVar, fc7Var, intValue);
                    break;
                }
                break;
            case 3:
                ((mwa) obj).a0();
                break;
            case 4:
                gxa gxaVar = (gxa) obj;
                if (!gxaVar.y.f && gxaVar.E.f) {
                    if (gxaVar.x.f) {
                        dxa dxaVar = gxaVar.a;
                        int i3 = gxaVar.b;
                        d6 d6Var = dxaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else if (gxaVar.c == fxa.b) {
                        bm.E3(4.0f, gxaVar, null);
                        break;
                    }
                }
                break;
            case 5:
                ((u2b) obj).dismiss();
                break;
            case 6:
                ((TableRow) obj).performClick();
                break;
            case 7:
                ((d4b) obj).run();
                break;
            case 8:
                ((d4b) obj).run();
                break;
            case 9:
                t5b t5bVar = (t5b) obj;
                new vab(t5bVar.b, t5bVar.g).show();
                break;
            case 10:
                ((m6b) obj).dismiss();
                break;
            case 11:
                ((h9b) obj).run();
                break;
            case 12:
                if (((tab) ((is0) obj).d).e > 0 && (R = LaunchActivity.R()) != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    R.showAsSheet(new fbb(), kh0Var);
                    break;
                }
                break;
            case 13:
                ((ydb) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new lv8(R2, 14, false));
                    break;
                }
                break;
            case 14:
                ((teb) obj).b.getImageReceiver().u0(false);
                break;
            case 15:
                bm.h3((gx9) obj, 100L);
                break;
            case 16:
                lfb lfbVar = (lfb) obj;
                TextView textView = lfbVar.F;
                TextView textView2 = lfbVar.E;
                cv8 cv8Var = lfbVar.G;
                if (cv8Var.getVisibility() != 0 || !cv8Var.y.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    cv8Var.performClick();
                    break;
                }
                break;
            case 17:
                ugb ugbVar = (ugb) obj;
                LongSparseArray longSparseArray = ugbVar.n;
                cc4 cc4Var = (cc4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = cc4Var.getStickerSet();
                if (stickerSet != null && ugbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (cc4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        ugbVar.e.a.h(cc4Var.getStickerSet());
                        break;
                    } else {
                        ugbVar.F(stickerSet, cc4Var);
                        break;
                    }
                }
                break;
            case 18:
                ((pkb) obj).onBackPressed();
                break;
            case 19:
                ykb ykbVar = (ykb) obj;
                ykbVar.onClick(ykbVar.b);
                break;
            case 20:
                mlb mlbVar = (mlb) ((i98) obj).h;
                if (mlbVar != null) {
                    mlbVar.run();
                    break;
                }
                break;
            case 21:
                znb znbVar = (znb) obj;
                znbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new job(znbVar, b2)).start();
                break;
            case 22:
                ((gub) obj).dismiss();
                break;
            case 23:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                bm.I3(f0Var);
                break;
            case 24:
                ((m6c) obj).b(true);
                break;
            case 25:
                ((m6c) ((io0) obj).c).b(true);
                break;
            case 26:
                cac cacVar = (cac) obj;
                ArrayList arrayList = cacVar.f;
                HashSet hashSet = cacVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User Z1 = cacVar.getMessagesController().Z1(Long.valueOf(cacVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        cacVar.getMessagesController().d4(chat2, false);
                        cacVar.getMessagesController().d0(chat2.id, Z1);
                    }
                    cacVar.finishFragment();
                    break;
                }
                break;
            case 27:
                ((rac) obj).b.getImageReceiver().u0(false);
                break;
            case 28:
                ((qgc) obj).dismiss();
                break;
            default:
                zv1 zv1Var = ((bt1) obj).E;
                if (zv1Var.getUserConfig().p() || ((chat = zv1Var.e) != null && chat.autotranslation)) {
                    zv1Var.getMessagesController().l4.L(zv1Var.a(), !r8.B(r0));
                } else {
                    i = ((e) zv1Var).currentAccount;
                    pk7.u1(i).Z3.edit().putInt("dialog_show_translate_count" + zv1Var.a(), 14).commit();
                    zv1Var.showDialog(new lv8((e) zv1Var, 13, false));
                }
                zv1Var.Ed(true);
                break;
        }
    }
}
