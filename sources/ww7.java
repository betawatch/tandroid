// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ww7 implements tw7 {
    public final xw7 a;
    public final WeakReference b;
    public final int c;

    public ww7(xw7 xw7Var, tw7 tw7Var) {
        this.a = xw7Var;
        this.b = new WeakReference(tw7Var);
        this.c = System.identityHashCode(tw7Var);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tw7 tw7Var = (tw7) this.b.get();
        if (tw7Var != null) {
            tw7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        tw7 tw7Var;
        if (this != obj) {
            return (obj instanceof ww7) && (tw7Var = (tw7) this.b.get()) != null && tw7Var == ((ww7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
