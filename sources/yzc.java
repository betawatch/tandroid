// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yzc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zzc b;

    public /* synthetic */ yzc(zzc zzcVar, byte b) {
        this.a = b;
        this.b = zzcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zzc zzcVar = this.b;
        switch (b) {
            case 0:
                zzcVar.b.setVisibility(8);
                break;
            default:
                zzcVar.c.setVisibility(8);
                break;
        }
    }
}
