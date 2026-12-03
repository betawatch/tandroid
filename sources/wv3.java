// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wv3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public wv3(ksb ksbVar) {
        this.a = (byte) 1;
        this.c = ksbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        of6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((ksb) this.c).k0 == null || ((String) this.b) == null || oj9.c0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((zv3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                ksb ksbVar = (ksb) obj;
                ncb ncbVar = ksbVar.m0;
                if (ksbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (ksbVar.w() && ksbVar.a()) {
                            if (!ksbVar.B()) {
                                CharSequence q = ksbVar.q();
                                if (q != null) {
                                    ol.g(q);
                                }
                            }
                            ksbVar.t();
                            ksbVar.e(true);
                            u6f u6fVar = ksbVar.D;
                            if (u6fVar != null) {
                                u6fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!ksbVar.I() && (r = ksbVar.r(ksbVar.W, false)) != null) {
                            ksbVar.u = 0;
                            ksbVar.v = r.length();
                            ksbVar.t();
                            ksbVar.v();
                            ol.r(ncbVar);
                            ol.d3(ncbVar);
                        }
                    } else if (itemId == 3) {
                        if (ksbVar.k0 != null) {
                            String language = of6.D0().y.getLanguage();
                            jt jtVar = ksbVar.k0;
                            CharSequence q2 = ksbVar.q();
                            String str = (String) this.b;
                            ncb ncbVar2 = new ncb(this, (byte) 21);
                            o oVar = jtVar.a;
                            o9c.L0(oVar.M, oVar.N, str, language, q2, null, ncbVar2);
                        }
                        ksbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (ksbVar.w()) {
                            fsb fsbVar = ksbVar.W;
                            s87 messageObject = fsbVar instanceof ld2 ? ((ld2) fsbVar).getMessageObject() : null;
                            if (messageObject != null && ksbVar.q() != null) {
                                ksbVar.H(ksbVar.u, ksbVar.v, messageObject);
                                ksbVar.e(true);
                            }
                        }
                        ksbVar.t();
                    } else if (itemId == 16908320) {
                        ksbVar.C();
                        ksbVar.t();
                    } else if (itemId == 16908322) {
                        ksbVar.G();
                        ksbVar.t();
                    } else {
                        ksbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((zv3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, of6.M0(2131746154, null));
                menu.add(0, 3, 2, of6.M0(2131743597, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((zv3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        ksb ksbVar;
        fsb fsbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((ksb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((ksb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (fsbVar = (ksbVar = (ksb) this.c).W) != null) {
                    CharSequence r = ksbVar.r(fsbVar, false);
                    if (!((ksb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((ksb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        ksb ksbVar2 = (ksb) this.c;
                        if (ksbVar2.Z || (ksbVar2.u <= 0 && ksbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((ksb) this.c) instanceof ln9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    ksb ksbVar3 = (ksb) this.c;
                    if (ksbVar3 instanceof ln9) {
                        try {
                            jsb jsbVar = ksbVar3.C;
                            context = jsbVar != null ? jsbVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                ksb ksbVar4 = (ksb) this.c;
                if (ksbVar4.k0 == null || ksbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    jye.b(((ksb) this.c).q().toString(), new wrb(this, menu), new wrb(this, menu), false);
                }
                return true;
        }
    }

    public wv3(zv3 zv3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = zv3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
