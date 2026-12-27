// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wj7 {
    public final hl a;
    public final long b;

    public wj7(hl hlVar, long j) {
        this.a = hlVar;
        this.b = j;
    }

    public static wj7 a() {
        return new wj7(hl.h(0L, il.a), 0L);
    }

    public static wj7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new wj7(hl.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        hl hlVar = this.a;
        if (hlVar != null && !hlVar.l()) {
            suggestedPost.price = hlVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
