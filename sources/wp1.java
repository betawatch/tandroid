// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wp1 implements v80, cc2, ia8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ wp1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // cc2
    public final void D() {
        int i;
        ku1 ku1Var = this.b;
        i = ((e) ku1Var).currentAccount;
        SharedPreferences sharedPreferences = rd7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + is7.r(ku1Var.q6, ku1Var.b(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + is7.r(ku1Var.q6, ku1Var.b(), false), z2).apply();
        if (d41.a(ku1Var)) {
            d41.S(z ? 1 : 0, ku1Var.getResourceProvider(), ku1Var).j();
        }
        ku1Var.Td(false);
    }

    @Override // cc2
    public final void F(int i) {
        ku1 ku1Var = this.b;
        if (i != 0) {
            ku1Var.getNotificationsController().M(ku1Var.q6, i, ku1Var.b());
            if (d41.a(ku1Var)) {
                d41.z(ku1Var, 5, i, ku1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (ku1Var.getMessagesController().t2(ku1Var.q6, ku1Var.b(), null)) {
            ku1Var.Zc(true);
        }
        if (d41.a(ku1Var)) {
            d41.z(ku1Var, 4, i, ku1Var.getResourceProvider()).j();
        }
    }

    @Override // v80
    public final void dismiss() {
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = ku1Var.p9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    break;
                }
                break;
            default:
                ku1Var.n0.V(null, null);
                break;
        }
    }

    @Override // ia8
    public final void k0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            this.b.startActivityForResult(createChooser, 1);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // v80
    public final void t(int i, int i2) {
        ku1 ku1Var = this.b;
        ku1Var.getMessagesController().a5(i, ku1Var.q6);
        if (ku1Var.z8 == null && ku1Var.y8 == null) {
            return;
        }
        ku1Var.o6();
        UndoView undoView = ku1Var.R3;
        if (undoView == null) {
            return;
        }
        long j = ku1Var.q6;
        w8d w8dVar = ku1Var.f;
        x8d x8dVar = ku1Var.z8;
        undoView.k(j, i2, w8dVar, Integer.valueOf(x8dVar != null ? x8dVar.ttl_period : ku1Var.y8.ttl_period), null, null);
    }

    @Override // cc2
    public final void y() {
        ku1 ku1Var = this.b;
        ku1Var.Zc(true);
        d41.A(ku1Var, ku1Var.getMessagesController().t2(ku1Var.q6, ku1Var.b(), null), ku1Var.Na).j();
    }

    @Override // cc2
    public final void z() {
        ku1 ku1Var = this.b;
        if (ku1Var.q6 == 0 || ku1Var.k4 == 3) {
            return;
        }
        if (ku1Var.f != null) {
            ku1Var.getMessagesController().n4(ku1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ku1Var.q6);
        if (ku1Var.b() != 0) {
            bundle.putLong("topic_id", ku1Var.b());
        }
        ku1Var.presentFragment(new uw8(bundle, ku1Var.Na));
    }

    @Override // v80
    public final void J() {
    }

    @Override // cc2
    public final void w() {
    }

    @Override // ia8
    public final void h(ArrayList arrayList) {
    }
}
