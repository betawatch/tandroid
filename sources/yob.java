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
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yob(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x040a A[Catch: all -> 0x0434, TryCatch #0 {all -> 0x0434, blocks: (B:204:0x0351, B:207:0x0361, B:209:0x0381, B:211:0x038b, B:213:0x039b, B:215:0x03a1, B:218:0x03f2, B:220:0x040a, B:221:0x040e, B:226:0x03c5, B:228:0x03c9), top: B:203:0x0351 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        Object[] objArr;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        je4 je4Var;
        ml8 ml8Var;
        s50 s50Var;
        zm9 zm9Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((snb) obj2).a((LongSparseIntArray) obj);
                break;
            case 1:
                ((zob) obj2).f((snb) obj);
                break;
            case 2:
                ((snb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 3:
                zob zobVar = (zob) obj2;
                bec becVar = (bec) obj;
                ms7 ms7Var = zobVar.b;
                SQLiteDatabase sQLiteDatabase = ms7Var.b;
                try {
                    long n = cm3.n(becVar.peer);
                    TL_stories.StoryItem storyItem = becVar.story;
                    int i2 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                pqb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
                                byteBufferValue.reuse();
                            }
                            if (byteBufferValue2 != null) {
                                byteBufferValue2.reuse();
                            }
                            objArr = true;
                        } else {
                            objArr = false;
                        }
                        queryFinalized.dispose();
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2).stepThis().dispose();
                        if (objArr != false) {
                            i = -1;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                            int intValue = queryFinalized2.next() ? queryFinalized2.intValue(1) : 0;
                            queryFinalized2.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized22 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized22.next()) {
                        }
                        queryFinalized22.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            zobVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
                            boolean next = queryFinalized3.next();
                            queryFinalized3.dispose();
                            if (!next) {
                                i = 1;
                                SQLiteCursor queryFinalized222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                                if (queryFinalized222.next()) {
                                }
                                queryFinalized222.dispose();
                                Locale locale222 = Locale.US;
                                sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized2222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized2222.next()) {
                        }
                        queryFinalized2222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    ms7Var.p(th, true);
                    return;
                }
            case 4:
                Runnable runnable = (Runnable) obj;
                if (!((ey0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 5:
                ey0 ey0Var = (ey0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((yob) ey0Var.d).run();
                apb apbVar = (apb) ey0Var.e;
                if (apbVar != null) {
                    apbVar.J();
                    break;
                }
                break;
            case 6:
                bpb bpbVar = (bpb) obj2;
                View view = (View) obj;
                bpbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                o71 o71Var = bpbVar.H;
                if (o71Var != null) {
                    o71Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                bpbVar.N = false;
                bpbVar.e();
                break;
            case 7:
                ppb ppbVar = (ppb) obj2;
                oj6 oj6Var = (oj6) obj;
                oj6 oj6Var2 = ppbVar.a;
                if (oj6Var == oj6Var2 && oj6Var2 != null) {
                    CharacterStyle characterStyle = oj6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        qpb qpbVar = ppbVar.v;
                        kj6 kj6Var = ppbVar.c;
                        Objects.requireNonNull(kj6Var);
                        qpbVar.O.H((URLSpan) characterStyle, qpbVar, new ubb((Object) kj6Var, (byte) 23));
                        ppbVar.a = null;
                        break;
                    }
                }
                break;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                ip1 ip1Var = (ip1) obj;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                ip1Var.run();
                break;
            case 9:
                Runnable runnable2 = (Runnable) obj;
                if (!((kqb) obj2).i) {
                    runnable2.run();
                    break;
                }
                break;
            case 10:
                vqb vqbVar = (vqb) obj2;
                TLObject tLObject = (TLObject) obj;
                vqbVar.e1 = 0;
                if (tLObject instanceof Vector) {
                    vqbVar.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    for (int i3 = 0; i3 < vector.objects.size(); i3++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i3);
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
                            vqbVar.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 11:
                lrb lrbVar = (lrb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject2;
                    wp7.w1(lrbVar.a).q4(webpagepreview.users, false);
                    wp7.w1(lrbVar.a).j4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            lrbVar.a2 = webPage;
                            if (lrb.X0(webPage)) {
                                TLRPC.WebPage webPage2 = lrbVar.a2;
                                j = webPage2 == null ? 0L : webPage2.id;
                                lrbVar.Z1 = j;
                                lrbVar.a2 = null;
                                lrbVar.b2 = j != 0;
                                je4Var = lrbVar.R1;
                                if (je4Var != null) {
                                    je4Var.O(true);
                                    break;
                                }
                            } else {
                                lrbVar.Z1 = 0L;
                            }
                        } else {
                            lrbVar.a2 = null;
                            lrbVar.Z1 = 0L;
                        }
                        j = 0;
                        lrbVar.b2 = j != 0;
                        je4Var = lrbVar.R1;
                        if (je4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                lrbVar.b2 = j != 0;
                je4Var = lrbVar.R1;
                if (je4Var != null) {
                }
                break;
            case 12:
                lrb lrbVar2 = (lrb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) lrbVar2.getContext().getSystemService("clipboard");
                o04 o04Var = lrbVar2.S1.d;
                r2 = ((TextUtils.isEmpty(o04Var.getText()) || TextUtils.equals(o04Var.getText(), "https://") || TextUtils.isEmpty(o04Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                g09.u(textView.animate().alpha(r2 != 0 ? 1.0f : 0.0f).scaleX(r2 != 0 ? 1.0f : 0.7f).scaleY(r2 == 0 ? 0.7f : 1.0f), c93.h, 300L);
                break;
            case 13:
                orb orbVar = (orb) obj2;
                ls5 ls5Var = (ls5) obj;
                orbVar.d.removeView(ls5Var);
                if (ls5Var == orbVar.c) {
                    orbVar.b = null;
                    orbVar.invalidate();
                    orbVar.b(false);
                    break;
                }
                break;
            case 14:
                qsb qsbVar = (qsb) obj2;
                HashMap i0 = ((ms7) obj).i0();
                if (!i0.isEmpty()) {
                    an.h3(new yob(qsbVar, i0, (byte) 15));
                    break;
                }
                break;
            case 15:
                qsb qsbVar2 = (qsb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = qsbVar2.I1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    qsbVar2.I1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 16:
                y71 y71Var = (y71) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (y71Var != null) {
                    y71Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 17:
                nub nubVar = (nub) obj2;
                nubVar.d(false);
                an.r(nubVar.k2);
                nubVar.k2 = null;
                nubVar.W1 = false;
                ((Runnable) obj).run();
                break;
            case 18:
                ((yob) obj).run();
                ((nub) obj2).p0();
                break;
            case 19:
                fvb fvbVar = (fvb) obj;
                gvb gvbVar = ((xub) obj2).d;
                fm8 currentPeerView = gvbVar.r0.getCurrentPeerView();
                if (currentPeerView != null && (ml8Var = currentPeerView.G0) != null && (s50Var = gvbVar.J0) != null && ((fvb) s50Var.c) == fvbVar) {
                    ml8Var.invalidate();
                    break;
                }
                break;
            case 20:
                wp7.w1(((rxb) obj2).a.a).C5((TLRPC.EmojiStatus) obj, null);
                break;
            case 21:
                ((dq3) obj2).a((TLRPC.Chat) obj);
                break;
            case 22:
                eqd eqdVar = (eqd) obj2;
                eqdVar.b((File) obj, eqdVar.l0);
                an.h3(new tt4(eqdVar, r2));
                break;
            case 23:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                fqd.w = str;
                if (str == null) {
                    fqd.w = String.format("(%.06f, %.06f)", Double.valueOf(fqd.x), Double.valueOf(fqd.y));
                }
                fqd.v1();
                pn9 pn9Var = themeActivity.b;
                if (pn9Var != null && (zm9Var = (zm9) pn9Var.N(themeActivity.c0)) != null) {
                    View view2 = zm9Var.a;
                    if (view2 instanceof wod) {
                        ((wod) view2).c(oo6.M0(2131753735, "AutoNightUpdateLocation"), fqd.w, false, false);
                        break;
                    }
                }
                break;
            case 24:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().Z4(true);
                if (view3 instanceof cnd) {
                    ((cnd) view3).setChecked(themeActivity2.getMessagesController().n5());
                    break;
                }
                break;
            case 25:
                atd atdVar = (atd) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (atdVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    atdVar.F0.c(atdVar.P0[0]);
                    break;
                }
                break;
            case 26:
                ((jtd) obj2).j0((TLRPC.TL_theme) obj);
                break;
            case 27:
                ((jtd) obj2).i0((String) obj);
                break;
            case 28:
                ((f) obj2).I1((eqd) obj);
                break;
            default:
                zud zudVar = (zud) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (zudVar.n && !zudVar.l) {
                    zudVar.d.add(new yud(zudVar, bitmap));
                    zudVar.n = false;
                    zudVar.q.invalidate();
                    break;
                }
                break;
        }
    }
}
