// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wb7 {
    public final ck a;
    public final long b;

    public wb7(ck ckVar, long j) {
        this.a = ckVar;
        this.b = j;
    }

    public static wb7 a() {
        return new wb7(ck.h(0L, dk.a), 0L);
    }

    public static wb7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new wb7(ck.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        ck ckVar = this.a;
        if (ckVar != null && !ckVar.l()) {
            suggestedPost.price = ckVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
