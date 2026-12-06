// default package

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ wt(p11 p11Var, wd[] wdVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = p11Var;
        this.f = wdVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ef9 L;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                o oVar = (o) this.e;
                TLObject tLObject = this.b;
                int i2 = this.c;
                TLRPC.WebPage webPage = (TLRPC.WebPage) this.f;
                k97 k97Var = (k97) this.h;
                boolean z3 = this.d;
                String str = (String) this.n;
                boolean z4 = tLObject instanceof TLRPC.TL_messages_webPage;
                TLObject tLObject2 = tLObject;
                if (z4) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    qh7.s1(i2).k4(tL_messages_webPage.users, false);
                    qh7.s1(i2).d4(tL_messages_webPage.chats, false);
                    tLObject2 = tL_messages_webPage.webpage;
                }
                if (!(tLObject2 instanceof TLRPC.TL_webPage)) {
                    if (tLObject2 instanceof TLRPC.TL_webPageNotModified) {
                        TLRPC.TL_webPageNotModified tL_webPageNotModified = (TLRPC.TL_webPageNotModified) tLObject2;
                        TL_iv.Page page = webPage.cached_page;
                        if (page != null) {
                            int i3 = page.views;
                            int i4 = tL_webPageNotModified.cached_page_views;
                            if (i3 != i4) {
                                page.views = i4;
                                page.flags |= 8;
                                while (true) {
                                    m[] mVarArr = oVar.v0;
                                    if (i >= mVarArr.length) {
                                        if (k97Var != null) {
                                            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                            tL_messages_messages.messages.add(k97Var.k);
                                            gk7.a0(i2).j1(-2, 0, k97Var.r1 ? 1 : 0, k97.B0(k97Var.k), 0L, tL_messages_messages, false);
                                            break;
                                        }
                                    } else {
                                        vx vxVar = mVarArr[i].c;
                                        if (vxVar.F == webPage && (L = oVar.v0[i].b.L(vxVar.b() - 1)) != null) {
                                            oVar.v0[i].c.y(L);
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) tLObject2;
                    if (tL_webPage.cached_page != null) {
                        if (!oVar.e0.isEmpty() && oVar.e0.get(0) == webPage) {
                            if (k97Var != null) {
                                k97Var.k.media.webpage = tL_webPage;
                                TLRPC.TL_messages_messages tL_messages_messages2 = new TLRPC.TL_messages_messages();
                                tL_messages_messages2.messages.add(k97Var.k);
                                gk7.a0(i2).j1(-2, 0, k97Var.r1 ? 1 : 0, k97.B0(k97Var.k), 0L, tL_messages_messages2, false);
                            }
                            ArrayList arrayList = oVar.e0;
                            if (z3) {
                                arrayList.add(tL_webPage);
                            } else {
                                arrayList.set(0, tL_webPage);
                            }
                            if (oVar.e0.size() == 1) {
                                a.b.getSharedPreferences("articles", 0).edit().remove("article" + tL_webPage.id).commit();
                                oVar.c0(z3 ? 1 : 0, tL_webPage, false);
                                if (str != null) {
                                    oVar.T(str, false);
                                }
                            }
                        }
                        qm6 qm6Var = new qm6(1);
                        qm6Var.k(tL_webPage.id, tL_webPage);
                        gk7 a0 = gk7.a0(i2);
                        if (!gk7.s0(qm6Var)) {
                            a0.a.b(new yh7(a0, qm6Var, z2 ? 1 : 0));
                            break;
                        }
                    }
                }
                break;
            default:
                p11 p11Var = (p11) this.e;
                wd[] wdVarArr = (wd[]) this.f;
                TLObject tLObject3 = this.b;
                int i5 = this.c;
                Uri uri = (Uri) this.h;
                Context context = (Context) this.n;
                boolean z5 = this.d;
                if (p11Var != null) {
                    p11Var.b();
                } else {
                    try {
                        wdVarArr[0].dismiss();
                    } catch (Throwable unused) {
                    }
                    wdVarArr[0] = null;
                }
                if (tLObject3 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject3;
                    qh7.s1(i5).k4(webpagepreview.users, false);
                    qh7.s1(i5).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        TLRPC.WebPage webPage2 = tL_messageMediaWebPage.webpage;
                        if ((webPage2 instanceof TLRPC.TL_webPage) && webPage2.cached_page != null) {
                            yt7.f(i5).k(94, tL_messageMediaWebPage.webpage, uri.toString());
                            String uri2 = uri.toString();
                            if (kd4.h != null && uri2.equals(kd4.i)) {
                                kd4.i = null;
                                if (!z) {
                                    nd4 nd4Var = kd4.h;
                                    nd4Var.g = "open_link";
                                    nd4Var.h = "external";
                                }
                            }
                            if (z) {
                                q11.r(context, uri, z5, false);
                                break;
                            }
                        }
                    }
                }
                z = false;
                String uri22 = uri.toString();
                if (kd4.h != null) {
                    kd4.i = null;
                    if (!z) {
                    }
                }
                if (z) {
                }
                break;
        }
    }

    public /* synthetic */ wt(o oVar, TLObject tLObject, int i, TLRPC.WebPage webPage, k97 k97Var, boolean z, String str) {
        this.e = oVar;
        this.b = tLObject;
        this.c = i;
        this.f = webPage;
        this.h = k97Var;
        this.d = z;
        this.n = str;
    }
}
