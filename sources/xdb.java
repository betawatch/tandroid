// default package

import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xdb(rcb rcbVar, LongSparseIntArray longSparseIntArray) {
        this.a = (byte) 1;
        this.b = rcbVar;
        this.c = longSparseIntArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0241  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Runnable runnable;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        j94 j94Var;
        dc8 dc8Var;
        a40 a40Var;
        dd9 dd9Var;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                rcb rcbVar = (rcb) obj;
                ak7 ak7Var = ((ydb) obj2).b;
                SQLiteDatabase sQLiteDatabase = ak7Var.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized.next()) {
                        longSparseIntArray.put(queryFinalized.longValue(0), queryFinalized.intValue(1));
                    }
                } catch (Exception e) {
                    ak7Var.p(e, true);
                }
                pl.e3(new xdb(rcbVar, longSparseIntArray));
                break;
            case 1:
                ((rcb) obj).a((LongSparseIntArray) obj2);
                break;
            case 2:
                ((ydb) obj2).f((rcb) obj);
                break;
            case 3:
                ((rcb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                if (!((nw0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 5:
                nw0 nw0Var = (nw0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((xdb) nw0Var.d).run();
                zdb zdbVar = (zdb) nw0Var.e;
                if (zdbVar != null) {
                    zdbVar.K();
                    break;
                }
                break;
            case 6:
                aeb aebVar = (aeb) obj2;
                View view = (View) obj;
                aebVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                u51 u51Var = aebVar.H;
                if (u51Var != null) {
                    u51Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                aebVar.N = false;
                aebVar.e();
                break;
            case 7:
                oeb oebVar = (oeb) obj2;
                za6 za6Var = (za6) obj;
                za6 za6Var2 = oebVar.a;
                if (za6Var == za6Var2 && za6Var2 != null) {
                    CharacterStyle characterStyle = za6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        peb pebVar = oebVar.v;
                        va6 va6Var = oebVar.c;
                        Objects.requireNonNull(va6Var);
                        pebVar.L.H((URLSpan) characterStyle, pebVar, new icb(va6Var, (byte) 7));
                        oebVar.a = null;
                        break;
                    }
                }
                break;
            case 8:
                afb afbVar = (afb) obj2;
                oo3 oo3Var = (oo3) obj;
                if (oo3Var != null) {
                    afb.z = afbVar.b;
                    afb.A = oo3Var;
                }
                if (!afbVar.h) {
                    afbVar.f = oo3Var;
                    if (oo3Var != null && (runnable = afbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 9:
                lfb lfbVar = (lfb) obj2;
                TLObject tLObject = (TLObject) obj;
                lfbVar.e1 = 0;
                if (tLObject instanceof Vector) {
                    lfbVar.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    for (int i = 0; i < vector.objects.size(); i++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i);
                        TLRPC.Document document = stickerSetCovered.cover;
                        if (document == null && !stickerSetCovered.covers.isEmpty()) {
                            document = stickerSetCovered.covers.get(0);
                        }
                        if (document == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
                            TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                            if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                                document = tL_stickerSetFullCovered.documents.get(0);
                            }
                        }
                        if (document != null) {
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = document.id;
                            tL_inputDocument.access_hash = document.access_hash;
                            tL_inputDocument.file_reference = document.file_reference;
                            lfbVar.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 10:
                agb agbVar = (agb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject2;
                    kh7.s1(agbVar.a).k4(webpagepreview.users, false);
                    kh7.s1(agbVar.a).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            agbVar.X1 = webPage;
                            if (agb.W0(webPage)) {
                                TLRPC.WebPage webPage2 = agbVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                agbVar.W1 = j;
                                agbVar.X1 = null;
                                agbVar.Y1 = j != 0;
                                j94Var = agbVar.O1;
                                if (j94Var != null) {
                                    j94Var.O(true);
                                    break;
                                }
                            } else {
                                agbVar.W1 = 0L;
                            }
                        } else {
                            agbVar.X1 = null;
                            agbVar.W1 = 0L;
                        }
                        j = 0;
                        agbVar.Y1 = j != 0;
                        j94Var = agbVar.O1;
                        if (j94Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                agbVar.Y1 = j != 0;
                j94Var = agbVar.O1;
                if (j94Var != null) {
                }
                break;
            case 11:
                agb agbVar2 = (agb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) agbVar2.getContext().getSystemService("clipboard");
                cw3 cw3Var = agbVar2.P1.d;
                r2 = ((TextUtils.isEmpty(cw3Var.getText()) || TextUtils.equals(cw3Var.getText(), "https://") || TextUtils.isEmpty(cw3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                xq8.t(textView.animate().alpha(r2 != 0 ? 1.0f : 0.0f).scaleX(r2 != 0 ? 1.0f : 0.7f).scaleY(r2 == 0 ? 0.7f : 1.0f), j63.h, 300L);
                break;
            case 12:
                dgb dgbVar = (dgb) obj2;
                ok5 ok5Var = (ok5) obj;
                dgbVar.d.removeView(ok5Var);
                if (ok5Var == dgbVar.c) {
                    dgbVar.b = null;
                    dgbVar.invalidate();
                    dgbVar.b(false);
                    break;
                }
                break;
            case 13:
                fhb fhbVar = (fhb) obj2;
                HashMap h0 = ((ak7) obj).h0();
                if (!h0.isEmpty()) {
                    pl.e3(new xdb(fhbVar, h0, (byte) 14));
                    break;
                }
                break;
            case 14:
                fhb fhbVar2 = (fhb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = fhbVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    fhbVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 15:
                b61 b61Var = (b61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (b61Var != null) {
                    b61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 16:
                bjb bjbVar = (bjb) obj2;
                bjbVar.d(false);
                pl.r(bjbVar.h2);
                bjbVar.h2 = null;
                bjbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 17:
                ((xdb) obj).run();
                ((bjb) obj2).p0();
                break;
            case 18:
                tjb tjbVar = (tjb) obj;
                ujb ujbVar = ((ljb) obj2).d;
                wc8 currentPeerView = ujbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (dc8Var = currentPeerView.W0) != null && (a40Var = ujbVar.G0) != null && ((tjb) a40Var.c) == tjbVar) {
                    dc8Var.invalidate();
                    break;
                }
                break;
            case 19:
                kh7.s1(((fmb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                break;
            case 20:
                ((wl3) obj2).a((TLRPC.Chat) obj);
                break;
            case 21:
                kvb kvbVar = (kvb) obj2;
                kvbVar.b((File) obj, kvbVar.i0);
                pl.e3(new ho4(kvbVar, r2));
                break;
            case 22:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                lvb.w = str;
                if (str == null) {
                    lvb.w = String.format("(%.06f, %.06f)", Double.valueOf(lvb.x), Double.valueOf(lvb.y));
                }
                lvb.u1();
                td9 td9Var = themeActivity.b;
                if (td9Var != null && (dd9Var = (dd9) td9Var.L(themeActivity.Z)) != null) {
                    View view2 = dd9Var.a;
                    if (view2 instanceof bub) {
                        ((bub) view2).c(ag6.M0(2131753766, "AutoNightUpdateLocation"), lvb.w, false, false);
                        break;
                    }
                }
                break;
            case 23:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view3 instanceof hsb) {
                    ((hsb) view3).setChecked(themeActivity2.getMessagesController().h5());
                    break;
                }
                break;
            case 24:
                cyb cybVar = (cyb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (cybVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    cybVar.C0.c(cybVar.M0[0]);
                    break;
                }
                break;
            case 25:
                ((lyb) obj2).b0((TLRPC.TL_theme) obj);
                break;
            case 26:
                ((lyb) obj2).a0((String) obj);
                break;
            case 27:
                ((f) obj2).F1((kvb) obj);
                break;
            case 28:
                vzb vzbVar = (vzb) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (vzbVar.k && !vzbVar.i) {
                    vzbVar.d.add(new uzb(vzbVar, bitmap));
                    vzbVar.k = false;
                    vzbVar.n.invalidate();
                    break;
                }
                break;
            default:
                pl.g((String) obj);
                ((y0c) obj2).b(true);
                break;
        }
    }

    public /* synthetic */ xdb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
