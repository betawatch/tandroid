// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class voa {
    public int A;
    public int B;
    public int C;
    public Object D;
    public dh7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public fx1 J;
    public hma K;
    public boolean L;
    public boolean M;
    public ArrayList N;
    public String O;
    public int P;
    public long Q;
    public long R;
    public long S;
    public long T;
    public boolean U;
    public wj7 V;
    public boolean W;
    public long X;
    public long Y;
    public long Z;
    public String a;
    public j6c a0;
    public String b;
    public ArrayList b0;
    public TLRPC.MessageMedia c;
    public TLRPC.TL_photo d;
    public die e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public gy8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public hh7 r;
    public hh7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public hh7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static voa a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static voa b(String str, long j, hh7 hh7Var, hh7 hh7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, dh7 dh7Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, hh7Var, hh7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, dh7Var, z3, false);
    }

    public static voa c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, die dieVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, hh7 hh7Var, hh7 hh7Var2, TLRPC.WebPage webPage, boolean z, hh7 hh7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, dh7 dh7Var, boolean z3, boolean z4) {
        voa voaVar = new voa();
        voaVar.a = str;
        voaVar.b = str2;
        voaVar.c = messageMedia;
        voaVar.d = tL_photo;
        voaVar.e = dieVar;
        voaVar.f = user;
        voaVar.g = tL_document;
        voaVar.h = tL_game;
        voaVar.i = tL_messageMediaPoll;
        voaVar.m = tL_messageMediaInvoice;
        voaVar.p = j;
        voaVar.q = str3;
        voaVar.r = hh7Var;
        voaVar.s = hh7Var2;
        voaVar.t = webPage;
        voaVar.u = z;
        voaVar.v = hh7Var3;
        voaVar.w = arrayList;
        voaVar.x = replyMarkup;
        voaVar.y = hashMap;
        voaVar.z = z2;
        voaVar.A = i;
        voaVar.B = i2;
        voaVar.C = i3;
        voaVar.D = obj;
        voaVar.E = dh7Var;
        voaVar.F = z3;
        voaVar.G = z4;
        return voaVar;
    }

    public static voa d(TLRPC.MessageMedia messageMedia, long j, hh7 hh7Var, hh7 hh7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, hh7Var, hh7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static voa e(TLRPC.TL_document tL_document, die dieVar, String str, long j, hh7 hh7Var, hh7 hh7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, dieVar, null, tL_document, null, null, null, j, str, hh7Var, hh7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static voa f(TLRPC.TL_document tL_document, die dieVar, String str, long j, hh7 hh7Var, hh7 hh7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, dh7 dh7Var, boolean z2) {
        return c(null, str2, null, null, dieVar, null, tL_document, null, null, null, j, str, hh7Var, hh7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, dh7Var, z2, false);
    }

    public static voa g(TLRPC.User user, long j, hh7 hh7Var, hh7 hh7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, hh7Var, hh7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
